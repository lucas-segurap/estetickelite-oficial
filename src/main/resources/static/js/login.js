document.addEventListener("DOMContentLoaded", function () {

    "use strict";

    const formulario = document.querySelector(
        'form[action$="/login"]'
    );

    const campoEmail = document.getElementById("email");
    const campoSenha = document.getElementById("senha");

    if (!formulario || !campoEmail || !campoSenha) {
        return;
    }

    formulario.addEventListener("submit", function (evento) {

        const email = campoEmail.value.trim();
        const senha = campoSenha.value;

        if (email === "" || senha.trim() === "") {
            evento.preventDefault();

            if (email === "") {
                campoEmail.focus();
            } else {
                campoSenha.focus();
            }

            return;
        }

        if (!formulario.checkValidity()) {
            evento.preventDefault();
            formulario.reportValidity();
        }
    });

    campoEmail.addEventListener("blur", function () {
        campoEmail.value = campoEmail.value.trim();
    });

    [campoEmail, campoSenha].forEach(function (campo) {

        campo.addEventListener("input", function () {
            campo.removeAttribute("aria-invalid");
        });

    });

});