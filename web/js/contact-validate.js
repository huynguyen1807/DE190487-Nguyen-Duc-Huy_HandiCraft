document.getElementById('contactForm').addEventListener('submit', function(e) {
    let valid = true;

    const name = document.getElementsByName('name')[0].value.trim();
    const email = document.getElementsByName('email')[0].value.trim();
    const subject = document.getElementsByName('subject')[0].value.trim();
    const message = document.getElementsByName('message')[0].value.trim();

    document.getElementById('nameError').textContent = '';
    document.getElementById('emailError').textContent = '';
    document.getElementById('subjectError').textContent = '';
    document.getElementById('messageError').textContent = '';

    if (name === '') {
        document.getElementById('nameError').textContent = 'Please enter your name';
        valid = false;
    }

    if (email === '' || !email.includes('@')) {
        document.getElementById('emailError').textContent = 'Please enter a valid email address';
        valid = false;
    }

    if (subject === '') {
        document.getElementById('subjectError').textContent = 'Please enter your subject';
        valid = false;
    }

    if (message === '') {
        document.getElementById('messageError').textContent = 'Please enter a message';
        valid = false;
    }

    if (!valid) {
        e.preventDefault();
    }
});