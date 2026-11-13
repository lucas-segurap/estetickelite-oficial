
package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Agendamentos;
import com.br.estetickelite.Service.AgendamentosService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import java.util.Map;
import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Repository.VeiculosRepository;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class AgendamentoController {

    private final AgendamentosService agendamentosService;
    private final VeiculosRepository veiculosRepository;

    public AgendamentoController(
            AgendamentosService agendamentosService,
            VeiculosRepository veiculosRepository) {

        this.agendamentosService = agendamentosService;
        this.veiculosRepository = veiculosRepository;
    }

    @GetMapping("/agendamento")
    public String abrirAgendamento(
            HttpSession session,
            Model model) {

        Object clienteIdSessao = session.getAttribute("clienteId");

        if (clienteIdSessao == null) {
            return "redirect:/login?necessario";
        }

        try {
            Long clienteId = Long.valueOf(clienteIdSessao.toString());

            List<Veiculo> veiculos =
                    veiculosRepository.findByClienteId(clienteId);

            model.addAttribute("veiculos", veiculos);

            return "agendamento";

        } catch (NumberFormatException e) {
            return "redirect:/login?necessario";
        }
    }
    @PostMapping("/agendamento")
    public String salvarAgendamento(

            @RequestParam("veiculoCliente")
            String veiculo,

            @RequestParam("placaCliente")
            String placa,

            @RequestParam("servico")
            String servico,

            @RequestParam("dataCliente")
            String dataTexto,

            @RequestParam("horarioCliente")
            String horarioTexto,

            @RequestParam(value = "observacoesCliente", required = false)
            String observacoes,

            @RequestParam("pagamento")
            String pagamento,

            @RequestParam(value = "confirmacao", defaultValue = "false")
            boolean confirmacao,

            HttpSession session) {

        Object clienteIdSessao = session.getAttribute("clienteId");

        // Verifica se o cliente está conectado.
        if (clienteIdSessao == null) {
            return "redirect:/login?necessario";
        }

        if (!confirmacao) {
            return "redirect:/agendamento?erro=confirmacao";
        }

        // Validação do veículo.
        if (veiculo == null || veiculo.isBlank()) {
            return "redirect:/agendamento?erro=veiculo";
        }

        // Normalização e validação da placa.
        placa = placa.trim().toUpperCase();

        if (!placa.matches("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$")) {
            return "redirect:/agendamento?erro=placa";
        }

        try {

            DateTimeFormatter formatoData =
                    DateTimeFormatter.ofPattern("dd/MM/uuuu")
                            .withResolverStyle(ResolverStyle.STRICT);

            LocalDate data = LocalDate.parse(dataTexto, formatoData);

            LocalTime horario = LocalTime.parse(horarioTexto);

            if (data.isBefore(LocalDate.now())) {
                return "redirect:/agendamento?erro=data";
            }

            // Códigos dos serviços.
            Map<String, Integer> servicos = Map.ofEntries(
                    Map.entry("Lavagem técnica", 1),
                    Map.entry("Enceramento Wax", 2),
                    Map.entry("Revitalização de plásticos", 3),
                    Map.entry("Polimento de Pintura", 4),
                    Map.entry("Revitalização de Plásticos Internos", 5),
                    Map.entry("Vitrificação de Vidros", 6),
                    Map.entry("Descontaminação de Pintura", 7),
                    Map.entry("Polimento de Faróis", 8),
                    Map.entry("Combo Start", 9),
                    Map.entry("Combo Premium", 10),
                    Map.entry("Combo Elite", 11)
            );

            // Preços dos serviços.
            Map<String, BigDecimal> precos = Map.ofEntries(
                    Map.entry("Lavagem técnica", new BigDecimal("80.00")),
                    Map.entry("Enceramento Wax", new BigDecimal("250.00")),
                    Map.entry("Revitalização de plásticos", new BigDecimal("480.00")),
                    Map.entry("Polimento de Pintura", new BigDecimal("700.00")),
                    Map.entry("Revitalização de Plásticos Internos", new BigDecimal("380.00")),
                    Map.entry("Vitrificação de Vidros", new BigDecimal("600.00")),
                    Map.entry("Descontaminação de Pintura", new BigDecimal("580.00")),
                    Map.entry("Polimento de Faróis", new BigDecimal("150.00")),
                    Map.entry("Combo Start", new BigDecimal("300.00")),
                    Map.entry("Combo Premium", new BigDecimal("750.00")),
                    Map.entry("Combo Elite", new BigDecimal("1300.00"))
            );

            Integer tipoServico = servicos.get(servico);

            BigDecimal total = precos.get(servico);

            if (tipoServico == null || total == null) {
                return "redirect:/agendamento?erro=servico";
            }

            // Forma de pagamento.
            // O HTML envia 1 para Pix e 2 para Cartão.
            Integer formaPagamento = switch (pagamento) {
                case "1" -> 1;
                case "2" -> 2;
                case "3" -> 3;
                default -> null;
            };

            if (formaPagamento == null) {
                return "redirect:/agendamento?erro=pagamento";
            }

            // Criação do agendamento.
            Agendamentos agendamento = new Agendamentos();

            agendamento.setClienteId(
                    Long.valueOf(clienteIdSessao.toString())
            );

            agendamento.setVeiculo(veiculo.trim());

            agendamento.setPlaca(placa);

            agendamento.setData(data);

            agendamento.setHorario(horario);

            agendamento.setObservacoes(
                    observacoes == null ? "" : observacoes.trim()
            );

            agendamento.setTipoServicos(tipoServico);

            agendamento.setTotalServicos(total);

            agendamento.setFormaPag(formaPagamento);

            agendamento.setStatus("AGENDADO");

            // Salva no banco.
            Agendamentos salvo = agendamentosService.salvar(agendamento);

            System.out.println("=== AGENDAMENTO SALVO ===");
            System.out.println("ID: " + salvo.getId());
            System.out.println("Cliente ID: " + salvo.getClienteId());
            System.out.println("Veículo: " + salvo.getVeiculo());
            System.out.println("Placa: " + salvo.getPlaca());
            System.out.println("Serviço: " + salvo.getTipoServicos());
            System.out.println("Valor: " + salvo.getTotalServicos());
            System.out.println("Data: " + salvo.getData());
            System.out.println("Horário: " + salvo.getHorario());

            return "redirect:/agendamento?sucesso";

        } catch (DateTimeParseException e) {

            return "redirect:/agendamento?erro=data";

        } catch (NumberFormatException e) {

            return "redirect:/login?necessario";
        }
    }
}
