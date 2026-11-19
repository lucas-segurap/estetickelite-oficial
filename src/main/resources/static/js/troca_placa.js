let padraoPlaca = "antigo";

    function selecionarPadraoPlaca(padrao) {

    padraoPlaca = padrao;

    const placa = document.getElementById("placa");
    const ajuda = document.getElementById("ajudaPlaca");

    const btnAntigo = document.getElementById("btnPlacaAntiga");
    const btnMercosul = document.getElementById("btnPlacaMercosul");

    if (padrao === "antigo") {

    placa.placeholder = "ABC1234";
    placa.pattern = "[A-Za-z]{3}[0-9]{4}";

    ajuda.textContent =
    "Padrão antigo: 3 letras e 4 números.";

    btnAntigo.classList.add("ativa");
    btnMercosul.classList.remove("ativa");

} else {

    placa.placeholder = "ABC1D23";
    placa.pattern = "[A-Za-z]{3}[0-9][A-Za-z][0-9]{2}";

    ajuda.textContent =
    "Mercosul: 3 letras, 1 número, 1 letra e 2 números.";

    btnMercosul.classList.add("ativa");
    btnAntigo.classList.remove("ativa");

}

    placa.value = "";
    document.getElementById("erroPlaca").textContent = "";

    placa.focus();

}

    function validarPlacaInput() {

    const placa = document.getElementById("placa");
    const erro = document.getElementById("erroPlaca");

    placa.value = placa.value
    .toUpperCase()
    .replace(/[^A-Z0-9]/g, "");

    if (placa.value.length > 7) {
    placa.value = placa.value.substring(0, 7);
}

    if (placa.value.length === 7 && !placa.checkValidity()) {

    erro.textContent = "Placa incompatível com o padrão selecionado.";

} else {

    erro.textContent = "";

}

}


