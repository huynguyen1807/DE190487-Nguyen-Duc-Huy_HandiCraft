function toggleAnswer(element) {
    element.classList.toggle('active');
    var answer = element.nextElementSibling;
    if (answer.style.display === 'block') {
        answer.style.display = 'none';
    } else {
        answer.style.display = 'block';
    }
}