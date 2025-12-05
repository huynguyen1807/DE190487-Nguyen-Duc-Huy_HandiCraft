// Message formatting helper
function formatMessage(text) {
    return text.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
}
function extractJSONFromResponse(responseText) {
    try {
        // Match the JSON block between ```json and ```
        const jsonMatch = responseText.match(/```json([\s\S]*?)```/);
        if (jsonMatch) {
            const jsonString = jsonMatch[1].trim();
            return JSON.parse(jsonString);
        }
        return null;
    } catch (e) {
        console.error("[ERROR] JSON extraction failed:", e);
        return null;
    }
}
// Add message to chat UI
function addMessageToChat(sender, message) {
    const chatbox = document.getElementById('chatbox');
    const msgDiv = document.createElement('div');
    msgDiv.className = `msg ${sender}`;
    msgDiv.innerHTML = `<b>${sender === 'user' ? 'You' : 'HandiCraft AI'}:</b> ${formatMessage(message)}`;
    chatbox.appendChild(msgDiv);
    chatbox.scrollTop = chatbox.scrollHeight;
}
let pendingCartAction = null;
// Main send message function
function sendMessage() {
    const userInput = document.getElementById("userInput").value.trim();
    if (!userInput)
        return;

    // Debug: Log outgoing message
    console.log("[DEBUG] Outgoing message:", userInput);
    
    const lowerInput = userInput.toLowerCase();
    addMessageToChat('user', userInput);
    document.getElementById("userInput").value = '';

    if (pendingCartAction && (lowerInput === "yes" || lowerInput === "no")) {
        if (lowerInput === "yes") {
            addToCart(
                    pendingCartAction.productId,
                    pendingCartAction.productDetailId,
                    pendingCartAction.quantity
                    );
            addMessageToChat('agent', "✅ Item added to cart successfully!");
        } else {
            addMessageToChat('agent', "❌ Okay, I won't add that item.");
        }

        pendingCartAction = null;
        return;
    }

    // ✅ 2. Otherwise send request to server
    const isCartCommand = detectCartCommand(userInput);

    fetch("chat", {
        method: "POST",
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({message: userInput, isPotentialCartAction: isCartCommand})
    })
            .then(async response => {
                // Debug: Log raw response
                console.groupCollapsed("[DEBUG] Raw Response");
                console.log("Status:", response.status, response.statusText);
                console.log("URL:", response.url);
                console.log("Headers:", Object.fromEntries(response.headers.entries()));
                console.groupEnd();

                const contentType = response.headers.get('content-type');
                const responseText = await response.text();

                // Debug: Log response content
                console.group("[DEBUG] Response Content");
                console.log("Content-Type:", contentType);
                console.log("Raw Text:", responseText);

                const extractedJson = extractJSONFromResponse(responseText);
                console.log("[DEBUG] Using extracted JSON:", extractedJson);
                console.groupEnd();

                if (!response.ok) {
                    throw new Error(`HTTP ${response.status}: ${response.statusText}`);
                }


                if (extractedJson) {
                    console.log("[DEBUG] Using extracted JSON:", extractedJson);
                    if (extractedJson.isCartAction) {
                        console.log("[CART] Starting confirmation flow");
                        return {
                            isCartAction: true,
                            needsConfirmation: true,
                            productId: extractedJson.productId,
                            productDetailId: extractedJson.productDetailId,
                            quantity: extractedJson.quantity,
                            productName: extractedJson.productName || `Product ${extractedJson.productId}`,
                            price: extractedJson.price || "",
                            _originalData: extractedJson // Keep reference to original data
                        };
                    }
                    return extractedJson;
                }

                // Fallback to regular JSON parsing if content-type matches
                if (contentType?.includes('application/json')) {
                    try {
                        const jsonData = JSON.parse(responseText);
                        console.log("[DEBUG] Parsed JSON:", jsonData);
                        if (!jsonData.isCartAction && isCartCommand) {
                            jsonData.isCartAction = true;
                            jsonData.confirmed = shouldAutoConfirm(userInput);
                        }
                        return jsonData;
                    } catch (e) {
                        console.error("[ERROR] JSON Parse Error:", e);
                        throw new Error("Invalid JSON response");
                    }
                }

                // Final fallback - plain text response
                return {
                    message: responseText,
                    isCartAction: false,
                    needsConfirmation: false
                };
            })
            .then(data => {
                // Debug: Log processed data
                console.group("[DEBUG] Processed Data");
                console.log("Full Data Object:", data);
                console.log("Data Type:", typeof data);
                console.log("Keys:", Object.keys(data));
                if (data.isCartAction)
                    console.log("Cart Action Data:", {
                        productId: data.productId,
                        quantity: data.quantity
                    });
                console.groupEnd();

//                if (data.isCartAction && data.needsConfirmation) {
//                    console.log("[ACTION] Handling cart action");
//                    addToCart(data.productId, data.productDetailId, data.quantity);
//                }
////                else if (data.needsConfirmation) {
////                    console.log("[ACTION] Creating confirmation dialog");
////                    createConfirmationDialog(data);}
//                else {
//                    console.log("[ACTION] Displaying regular message");
//                    addMessageToChat('agent', data.message);
//                }
                if (data.isCartAction && data.needsConfirmation) {
                    pendingCartAction = data;
                    const actualName = data._originalData?.name || data.productName || "item(s)";
                    const msg = data.message || `🛒 Do you want to add ${data.quantity} ${actualName} to your cart?`;
                    addMessageToChat('agent', msg);
                } else {
                    const msg = data.message || "🤖 I didn't understand that. Please try again.";
                    addMessageToChat('agent', msg);
                }

            })
            .catch(err => {
                console.group("[ERROR] Fetch Error");
                console.error("Error Message:", err.message);
                console.error("Stack Trace:", err.stack);
                if (err.response)
                    console.error("Response:", err.response);
                console.groupEnd();

                addMessageToChat('agent', `Error: ${err.message.split('\n')[0]}`);
            });
}

function addMessageToChat(sender, message) {
    const chatbox = document.getElementById("chatbox");
    const msg = document.createElement('div');
    msg.className = `msg ${sender}`;
    msg.innerHTML = `<b>${sender === 'user' ? 'You' : 'HandiCraft AI'}:</b> ${message}`;
    chatbox.appendChild(msg);
    chatbox.scrollTop = chatbox.scrollHeight;
}

function shouldAutoConfirm(message) {
    const confirmPatterns = [
        /add \d+ to cart/i,
        /buy now/i,
        /purchase \d+/i,
        /^yes,? add/i,
        /confirm order/i
    ];

    return confirmPatterns.some(pattern => pattern.test(message));
}

function detectCartCommand(message) {
    const cartKeywords = [
        'add to cart', 'buy', 'purchase', 'order',
        'get this', 'take this', 'want this',
        'add to basket', 'checkout', 'shop'
    ];

    const lowerMsg = message.toLowerCase();
    return cartKeywords.some(keyword => lowerMsg.includes(keyword));
}

// Cart action handlers
function handleCartAction(data) {
    try {
        addToCart(
                data.productId,
                data.productDetailId,
                data.quantity
                );
        addMessageToChat('agent', data.message);
    } catch (error) {
        addMessageToChat('agent', `Failed to add to cart: ${error.message}`);
    }
}
const createHiddenIframe = () => {
    const iframe = document.createElement('iframe');
    iframe.name = 'hidden-form-target';
    iframe.style.display = 'none';
    document.body.appendChild(iframe);
    return iframe;
};

// 2. Global iframe instance
const formIframe = createHiddenIframe();
function addToCart(productId, detailId, quantity) {
    // Create a hidden form and submit it
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = 'CartServlet';

    // Add form inputs
    function addInput(name, value) {
        const input = document.createElement('input');
        input.type = 'hidden';
        input.name = name;
        input.value = value;
        form.appendChild(input);
    }

    addInput('action', 'add');
    addInput('productId', productId);
    addInput('detailId', detailId);
    addInput('quantity', quantity);

    // Submit the form
    formIframe.onload = function () {
        try {
            const iframeDoc = formIframe.contentDocument || formIframe.contentWindow.document;
            const responseText = iframeDoc.body.textContent;

            if (responseText.includes('success') || responseText.includes('message')) {
                updateCartUI();
                addMessageToChat('agent', "Item added to cart successfully!");
            } else if (responseText.includes('error')) {
                addMessageToChat('agent', "Error: " + responseText.match(/error:?(.*)/i)[1]);
            }
        } catch (e) {
            console.error("Iframe error:", e);
        }
    };

    document.body.appendChild(form);
    form.submit();
    document.body.removeChild(form);
}

function handleCartConfirmation(userInput) {
    const lowerInput = userInput.toLowerCase();

    if (lowerInput === 'yes' || lowerInput === 'y') {
        // User confirmed - add to cart
        addToCart(
                pendingCartAction.productId,
                pendingCartAction.productDetailId,
                pendingCartAction.quantity
                );
        addMessageToChat('agent', `${pendingCartAction.productName} added to cart!`);
    } else if (lowerInput === 'no' || lowerInput === 'n') {
        // User declined
        addMessageToChat('agent', "Okay, I won't add this to your cart.");
    } else {
        // Unclear response - ask again
        addMessageToChat('agent', "Please answer with Yes or No. Should I add this to your cart?");
        return;
    }

    // Reset cart conversation state
    pendingCartAction = null;
    cartConversationActive = false;
}

function showLoginPrompt() {
    addMessageToChat('agent', 'Please <a href="/login">login</a> to add items to your cart');
}

// Input handler
function handleInput(event) {
    if (event.key === 'Enter' && !event.shiftKey) {
        event.preventDefault();
        sendMessage();
    }
}

// Initialize event listeners
document.addEventListener('DOMContentLoaded', function () {
    const input = document.getElementById('userInput');
    if (input) {
        input.addEventListener('keypress', handleInput);
    }

    const sendButton = document.getElementById('sendButton');
    if (sendButton) {
        sendButton.addEventListener('click', sendMessage);
    }
});