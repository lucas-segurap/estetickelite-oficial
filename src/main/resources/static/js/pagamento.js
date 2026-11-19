document.addEventListener("DOMContentLoaded", function () {

    const pagamentoPix = document.getElementById("pagamentoPix");
    const pagamentoCartao = document.getElementById("pagamentoCartao");

    const areaPix = document.getElementById("areaPix");
    const areaCartao = document.getElementById("areaCartao");

    const copiarPixDemo = document.getElementById("copiarPixDemo");
    const mensagemPixDemo = document.getElementById("mensagemPixDemo");

    const numeroCartaoDemo = document.getElementById("numeroCartaoDemo");
    const titularCartaoDemo = document.getElementById("titularCartaoDemo");
    const validadeCartaoDemo = document.getElementById("validadeCartaoDemo");
    const cvvCartaoDemo = document.getElementById("cvvCartaoDemo");

    const cartaoNumeroPreview = document.getElementById("cartaoNumeroPreview");
    const cartaoTitularPreview = document.getElementById("cartaoTitularPreview");
    const cartaoValidadePreview = document.getElementById("cartaoValidadePreview");

    function atualizarFormaPagamento() {

        if (!areaPix || !areaCartao) {
            return;
        }

        const pixSelecionado = pagamentoPix && pagamentoPix.checked;
        const cartaoSelecionado = pagamentoCartao && pagamentoCartao.checked;

        areaPix.hidden = !pixSelecionado;
        areaCartao.hidden = !cartaoSelecionado;
    }

    if (pagamentoPix) {
        pagamentoPix.addEventListener("change", atualizarFormaPagamento);
    }

    if (pagamentoCartao) {
        pagamentoCartao.addEventListener("change", atualizarFormaPagamento);
    }

    atualizarFormaPagamento();

    if (copiarPixDemo && mensagemPixDemo) {

        copiarPixDemo.addEventListener("click", function () {

            mensagemPixDemo.textContent =
                "Demonstração: o QR Code real será disponibilizado após a integração de pagamento.";
        });
    }

    if (numeroCartaoDemo && cartaoNumeroPreview) {

        numeroCartaoDemo.addEventListener("input", function () {

            const numeros = this.value
                .replace(/\D/g, "")
                .slice(0, 16);

            this.value = numeros.replace(/(\d{4})(?=\d)/g, "$1 ");

            cartaoNumeroPreview.textContent = numeros
                ? numeros.replace(/(\d{4})(?=\d)/g, "$1 ")
                : "•••• •••• •••• ••••";
        });
    }

    if (titularCartaoDemo && cartaoTitularPreview) {

        titularCartaoDemo.addEventListener("input", function () {

            const nome = this.value.trim().toUpperCase();

            cartaoTitularPreview.textContent =
                nome || "NOME DO TITULAR";
        });
    }

    if (validadeCartaoDemo && cartaoValidadePreview) {

        validadeCartaoDemo.addEventListener("input", function () {

            let numeros = this.value.replace(/\D/g, "").slice(0, 4);

            if (numeros.length > 2) {
                numeros = numeros.slice(0, 2) + "/" + numeros.slice(2);
            }

            this.value = numeros;

            cartaoValidadePreview.textContent =
                numeros || "MM/AA";
        });
    }

    if (cvvCartaoDemo) {

        cvvCartaoDemo.addEventListener("input", function () {

            this.value = this.value
                .replace(/\D/g, "")
                .slice(0, 4);
        });
    }

});