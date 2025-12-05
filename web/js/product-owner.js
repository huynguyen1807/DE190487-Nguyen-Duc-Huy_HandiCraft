/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


// Product Owner JavaScript - product-owner.js

document.addEventListener('DOMContentLoaded', function() {
    // Initialize page
    initializeProductOwnerPage();
});

function initializeProductOwnerPage() {
    // Setup search functionality
    setupSearchFilters();
    
    // Setup delete confirmations
    setupDeleteConfirmations();
    
    // Setup pagination
    setupPagination();
    
    // Setup animations
    setupAnimations();
    
    // Setup tooltips
    setupTooltips();
    
    // Setup keyboard shortcuts
    setupKeyboardShortcuts();
    
    // Setup auto-save filter preferences
    setupFilterPreferences();
}

// Search and Filter Functions
function setupSearchFilters() {
    const searchForm = document.querySelector('.search-filters');
    const searchInput = document.querySelector('input[name="search"]');
    const categorySelect = document.querySelector('select[name="category"]');
    const sortSelect = document.querySelector('select[name="sort"]');
    
    if (searchForm) {
        // Real-time search with debouncing
        let searchTimeout;
        if (searchInput) {
            searchInput.addEventListener('input', function() {
                clearTimeout(searchTimeout);
                searchTimeout = setTimeout(() => {
                    searchForm.submit();
                }, 500); // 500ms delay
            });
        }
        
        // Auto-submit on filter changes
        if (categorySelect) {
            categorySelect.addEventListener('change', function() {
                searchForm.submit();
            });
        }
        
        if (sortSelect) {
            sortSelect.addEventListener('change', function() {
                searchForm.submit();
            });
        }
    }
}

// Delete Confirmation Functions
function setupDeleteConfirmations() {
    const deleteButtons = document.querySelectorAll('.btn-delete');
    
    deleteButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            
            const productName = this.closest('.product-card')
                .querySelector('.product-name').textContent.trim();
            
            if (confirm(`Are you sure you want to delete "${productName}"?\n\nThis action cannot be undone.`)) {
                window.location.href = this.href;
            }
        });
    });
}

// Pagination Functions
function setupPagination() {
    const paginationLinks = document.querySelectorAll('.pagination a');
    
    paginationLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            // Add loading state
            const loader = createLoader();
            document.body.appendChild(loader);
            
            // Optional: Add smooth scrolling to top
            setTimeout(() => {
                window.scrollTo({
                    top: 0,
                    behavior: 'smooth'
                });
            }, 100);
        });
    });
}

// Animation Functions
function setupAnimations() {
    // Animate stats on page load
    animateStats();
    
    // Setup hover effects for product cards
    setupCardHoverEffects();
    
    // Setup loading animations
    setupLoadingAnimations();
}

function animateStats() {
    const statNumbers = document.querySelectorAll('.stat-number');
    
    statNumbers.forEach(stat => {
        const finalValue = parseInt(stat.textContent);
        if (!isNaN(finalValue)) {
            animateNumber(stat, 0, finalValue, 1000);
        }
    });
}

function animateNumber(element, start, end, duration) {
    const startTime = performance.now();
    
    function updateNumber(currentTime) {
        const elapsed = currentTime - startTime;
        const progress = Math.min(elapsed / duration, 1);
        
        const current = Math.floor(start + (end - start) * progress);
        element.textContent = current;
        
        if (progress < 1) {
            requestAnimationFrame(updateNumber);
        }
    }
    
    requestAnimationFrame(updateNumber);
}

function setupCardHoverEffects() {
    const productCards = document.querySelectorAll('.product-card');
    
    productCards.forEach(card => {
        card.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-8px) scale(1.02)';
        });
        
        card.addEventListener('mouseleave', function() {
            this.style.transform = 'translateY(0) scale(1)';
        });
    });
}

function setupLoadingAnimations() {
    const buttons = document.querySelectorAll('.btn, .filter-btn, .add-product-btn');
    
    buttons.forEach(button => {
        button.addEventListener('click', function() {
            if (!this.classList.contains('loading')) {
                this.classList.add('loading');
                this.innerHTML = '<span class="spinner"></span> Loading...';
            }
        });
    });
}

// Tooltip Functions
function setupTooltips() {
    const tooltipElements = document.querySelectorAll('[data-tooltip]');
    
    tooltipElements.forEach(element => {
        element.addEventListener('mouseenter', showTooltip);
        element.addEventListener('mouseleave', hideTooltip);
    });
}

function showTooltip(e) {
    const tooltipText = e.target.getAttribute('data-tooltip');
    const tooltip = document.createElement('div');
    tooltip.className = 'tooltip';
    tooltip.textContent = tooltipText;
    
    document.body.appendChild(tooltip);
    
    const rect = e.target.getBoundingClientRect();
    tooltip.style.left = rect.left + (rect.width / 2) - (tooltip.offsetWidth / 2) + 'px';
    tooltip.style.top = rect.top - tooltip.offsetHeight - 10 + 'px';
    
    setTimeout(() => tooltip.classList.add('show'), 10);
}

function hideTooltip() {
    const tooltips = document.querySelectorAll('.tooltip');
    tooltips.forEach(tooltip => {
        tooltip.classList.remove('show');
        setTimeout(() => tooltip.remove(), 300);
    });
}

// Keyboard Shortcuts
function setupKeyboardShortcuts() {
    document.addEventListener('keydown', function(e) {
        // Ctrl/Cmd + K: Focus search
        if ((e.ctrlKey || e.metaKey) && e.key === 'k') {
            e.preventDefault();
            const searchInput = document.querySelector('input[name="search"]');
            if (searchInput) {
                searchInput.focus();
            }
        }
        
        // Ctrl/Cmd + N: Add new product
        if ((e.ctrlKey || e.metaKey) && e.key === 'n') {
            e.preventDefault();
            const addButton = document.querySelector('.add-product-btn');
            if (addButton) {
                window.location.href = addButton.href;
            }
        }
        
        // Escape: Clear search
        if (e.key === 'Escape') {
            const searchInput = document.querySelector('input[name="search"]');
            if (searchInput && searchInput === document.activeElement) {
                searchInput.value = '';
                searchInput.blur();
            }
        }
    });
}

// Filter Preferences
function setupFilterPreferences() {
    const searchForm = document.querySelector('.search-filters');
    
    if (searchForm) {
        // Load saved preferences
        loadFilterPreferences();
        
        // Save preferences on change
        searchForm.addEventListener('submit', saveFilterPreferences);
    }
}

function saveFilterPreferences() {
    const searchInput = document.querySelector('input[name="search"]');
    const categorySelect = document.querySelector('select[name="category"]');
    const sortSelect = document.querySelector('select[name="sort"]');
    
    const preferences = {
        search: searchInput ? searchInput.value : '',
        category: categorySelect ? categorySelect.value : '',
        sort: sortSelect ? sortSelect.value : 'default'
    };
    
    localStorage.setItem('productOwnerFilters', JSON.stringify(preferences));
}

function loadFilterPreferences() {
    const saved = localStorage.getItem('productOwnerFilters');
    if (saved) {
        const preferences = JSON.parse(saved);
        
        const searchInput = document.querySelector('input[name="search"]');
        const categorySelect = document.querySelector('select[name="category"]');
        const sortSelect = document.querySelector('select[name="sort"]');
        
        if (searchInput && !searchInput.value) {
            searchInput.value = preferences.search || '';
        }
        
        if (categorySelect && !categorySelect.value) {
            categorySelect.value = preferences.category || '';
        }
        
        if (sortSelect && !sortSelect.value) {
            sortSelect.value = preferences.sort || 'default';
        }
    }
}

// Utility Functions
function createLoader() {
    const loader = document.createElement('div');
    loader.className = 'page-loader';
    loader.innerHTML = '<div class="spinner"></div>';
    return loader;
}

function showNotification(message, type = 'info') {
    const notification = document.createElement('div');
    notification.className = `notification ${type}`;
    notification.textContent = message;
    
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.classList.add('show');
    }, 100);
    
    setTimeout(() => {
        notification.classList.remove('show');
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Image Loading Functions
function setupImageLoading() {
    const images = document.querySelectorAll('.product-image img');
    
    images.forEach(img => {
        img.addEventListener('load', function() {
            this.style.opacity = '1';
        });
        
        img.addEventListener('error', function() {
            this.style.display = 'none';
            this.parentElement.innerHTML = 'No Image';
        });
    });
}

// Bulk Operations (for future enhancement)
function setupBulkOperations() {
    const selectAllCheckbox = document.querySelector('#selectAll');
    const itemCheckboxes = document.querySelectorAll('.item-checkbox');
    const bulkActions = document.querySelector('.bulk-actions');
    
    if (selectAllCheckbox) {
        selectAllCheckbox.addEventListener('change', function() {
            itemCheckboxes.forEach(checkbox => {
                checkbox.checked = this.checked;
            });
            toggleBulkActions();
        });
    }
    
    itemCheckboxes.forEach(checkbox => {
        checkbox.addEventListener('change', toggleBulkActions);
    });
    
    function toggleBulkActions() {
        const checkedCount = document.querySelectorAll('.item-checkbox:checked').length;
        if (bulkActions) {
            bulkActions.style.display = checkedCount > 0 ? 'block' : 'none';
        }
    }
}

// Export functions for global use
window.ProductOwnerPage = {
    showNotification,
    setupImageLoading,
    setupBulkOperations
};