/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


$(document).ready(function() {
    $('#contactForm').submit(function(e) {
        e.preventDefault();
        $.ajax({
            url: 'contact',
            type: 'POST',
            data: $(this).serialize(),
            success: function(response) {
                $('#responseMsg').text('Your message has been sent successfully!');
                $('#contactForm')[0].reset();
            },
            error: function() {
                $('#responseMsg').text('There was an error sending your message.');
            }
        });
    });
});
