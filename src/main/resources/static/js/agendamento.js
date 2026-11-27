document.addEventListener("DOMContentLoaded", function () {

    const formulario = document.getElementById("formAgendamento");
    const campoData = document.getElementById("dataCliente");
    const campoHorario = document.getElementById("horarioCliente");
    const mensagemHorarios = document.getElementById("mensagemHorarios");

    if (!formulario) {
        console.warn("Formulário de agendamento não encontrado.");
        return;
    }

    // Máscara da data
    if (campoData) {

        campoData.addEventListener("input", function () {

            let valor = this.value.replace(/\D/g, "").substring(0, 8);

            if (valor.length > 4) {
                valor =
                    valor.substring(0, 2) + "/" +
                    valor.substring(2, 4) + "/" +
                    valor.substring(4);

            } else if (valor.length > 2) {
                valor =
                    valor.substring(0, 2) + "/" +
                    valor.substring(2);
            }

            this.value = valor;

            // Limpa os horários ao alterar a data
            limparHorarios();

        });

        campoData.addEventListener("change", consultarHorarios);
    }

    // Validação da data
    function validarData(valor) {

        const correspondencia =
            /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(valor);

        if (!correspondencia) {
            return false;
        }

        const dia = Number(correspondencia[1]);
        const mes = Number(correspondencia[2]);
        const ano = Number(correspondencia[3]);

        const data = new Date(ano, mes - 1, dia);

        if (
            data.getFullYear() !== ano ||
            data.getMonth() !== mes - 1 ||
            data.getDate() !== dia
        ) {
            return false;
        }

        const hoje = new Date();

        hoje.setHours(0, 0, 0, 0);
        data.setHours(0, 0, 0, 0);

        return data >= hoje;
    }

    // Limpa os horários
    function limparHorarios() {

        if (!campoHorario) {
            return;
        }

        campoHorario.disabled = true;

        campoHorario.innerHTML = `
            <option value="">
                Selecione uma data primeiro
            </option>
        `;

        if (mensagemHorarios) {
            mensagemHorarios.textContent =
                "Escolha uma data para consultar os horários disponíveis.";
        }
    }

    // Consulta os horários no servidor
    async function consultarHorarios() {

        if (!campoData || !campoHorario || !mensagemHorarios) {
            return;
        }

        const dataTexto = campoData.value.trim();

        limparHorarios();

        if (!dataTexto) {
            return;
        }

        if (!validarData(dataTexto)) {

            campoHorario.innerHTML = `
                <option value="">
                    Data inválida
                </option>
            `;

            mensagemHorarios.textContent =
                "Informe uma data válida, a partir de hoje.";

            return;
        }

        const partes = dataTexto.split("/");

        const dataISO =
            partes[2] + "-" +
            partes[1] + "-" +
            partes[0];

        campoHorario.innerHTML = `
            <option value="">
                Consultando horários...
            </option>
        `;

        mensagemHorarios.textContent =
            "Consultando disponibilidade...";

        try {

            const resposta = await fetch(
                `/agendamento/horarios?data=${encodeURIComponent(dataISO)}`
            );

            if (!resposta.ok) {
                throw new Error("Falha na consulta de horários.");
            }

            const horarios = await resposta.json();

            campoHorario.innerHTML = "";

            if (!Array.isArray(horarios) || horarios.length === 0) {

                campoHorario.innerHTML = `
                    <option value="">
                        Nenhum horário disponível
                    </option>
                `;

                campoHorario.disabled = true;

                mensagemHorarios.textContent =
                    "Não há horários disponíveis para essa data.";

                return;
            }

            campoHorario.innerHTML = `
                <option value="">
                    Selecione um horário
                </option>
            `;

            horarios.forEach(function (horario) {

                const opcao = document.createElement("option");

                opcao.value = horario;
                opcao.textContent = horario;

                campoHorario.appendChild(opcao);

            });

            campoHorario.disabled = false;

            mensagemHorarios.textContent =
                horarios.length +
                " horário(s) disponível(is) para esta data.";

        } catch (erro) {

            campoHorario.innerHTML = `
                <option value="">
                    Erro ao consultar horários
                </option>
            `;

            campoHorario.disabled = true;

            mensagemHorarios.textContent =
                "Não foi possível consultar os horários. Tente novamente.";

            console.error("Erro ao carregar horários:", erro);

        }
    }

    // Validação do formulário
    formulario.addEventListener("submit", function (event) {

        const dataDigitada = campoData
            ? campoData.value.trim()
            : "";

        if (!validarData(dataDigitada)) {

            event.preventDefault();

            alert(
                "Informe uma data válida, no formato DD/MM/AAAA, " +
                "que não seja anterior a hoje."
            );

            if (campoData) {
                campoData.focus();
            }

            return;
        }

        if (!campoHorario || !campoHorario.value) {

            event.preventDefault();

            alert("Selecione um horário disponível.");

            if (campoHorario) {
                campoHorario.focus();
            }

            return;
        }

        const pagamentoSelecionado = formulario.querySelector(
            'input[name="pagamento"]:checked'
        );

        if (!pagamentoSelecionado) {

            event.preventDefault();

            alert("Selecione uma forma de pagamento.");

            return;
        }

        const confirmacao = formulario.querySelector(
            'input[name="confirmacao"]'
        );

        if (!confirmacao || !confirmacao.checked) {

            event.preventDefault();

            alert("Confirme as informações do agendamento.");

            if (confirmacao) {
                confirmacao.focus();
            }

            return;
        }

    });

});