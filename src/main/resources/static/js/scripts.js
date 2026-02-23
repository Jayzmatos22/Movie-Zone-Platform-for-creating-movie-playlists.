
// Nota de filme
const inputRate = document.getElementById('rateMovie');
inputRate.addEventListener('input', () => {

    if (inputRate.value > 10) {
        inputRate.value = 10;
    }

    if (inputRate.value < 0) {
        inputRate.value = 0;
    }
});


// Data assistida.
const inputData = document.getElementById('dateView');
inputDate.addEventListener('change', () => {
    const now = new Date;
    now.setHours(0, 0, 0, 0);
    const inputedDate = new Date(inputData.value);
    inputedDate.setMinutes(inputedDate.getMinutes() + inputedDate.getTimezoneOffset());
    if (inputedDate > now) {
        alert("Data futura inválida! Por favor, escolha o dia de hoje ou uma data passada.");
        inputData.value = "";
    }
});

// Filme adicionar-sucesso
document.addEventListener('DOMContentLoaded', () => {
    const alertas = document.querySelectorAll('.toast-notificacao');
    alertas.forEach((elemento) => {
        console.log("Alerta encontrado, iniciando contagem..."); // Isso ajuda a testar no F12

        setTimeout(() => {
            // Aplica o efeito de sumir
            elemento.style.opacity = '0';
            elemento.style.transition = 'opacity 0.5s ease';

            // Remove do HTML após o efeito
            setTimeout(() => {
                elemento.remove();
            }, 500);
        }, 4000); // Fica visível por 4 segundos
    });
});