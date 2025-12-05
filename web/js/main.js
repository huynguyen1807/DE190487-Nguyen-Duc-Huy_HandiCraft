
document.addEventListener("DOMContentLoaded", function () {
    const toggles = document.querySelectorAll('.menu-toggle');
    toggles.forEach(toggle => {
        toggle.addEventListener('click', function () {
            const menu = this.nextElementSibling;
            menu.classList.toggle('hidden');
        });
    });
});

