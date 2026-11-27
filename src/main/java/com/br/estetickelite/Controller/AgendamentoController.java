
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
import org.springframework.web.bind.annotation.ResponseBody;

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

        System.out.println("Cliente ID existe na sessão: "
                + (clienteIdSessao != null));

        if (clienteIdSessao == null) {
            return "redirect:/login?necessario";
        }

        try {
            Long clienteId = Long.valueOf(clienteIdSessao.toString());

            System.out.println("Cliente ID: " + clienteId);

            List<Veiculo> veiculos =
                    veiculosRepository.findByClienteId(clienteId);

            System.out.println("Veículos encontrados: "
                    + veiculos.size());

            model.addAttribute("veiculos", veiculos);


            return "agendamento";

        } catch (NumberFormatException e) {
            return "redirect:/login?necessario";
        }
    }


    @PostMapping("/agendamento")
    public String salvarAgendamento(

            @RequestParam("veiculoId")
            Long veiculoId,


            @RequestParam("servico")
            String servico,

            @RequestParam("data")
            String dataTexto,

            @RequestParam("horario")
            String horarioTexto,

            @RequestParam(value = "observacoes", required = false)
            String observacoes,

            @RequestParam("pagamento")
            String pagamento,

            @RequestParam(value = "confirmacao", defaultValue = "false")
            boolean confirmacao,

            HttpSession session) {

        Object clienteIdSessao = session.getAttribute("clienteId");

        if (clienteIdSessao == null) {
            return "redirect:/login?necessario";
        }

        if (!confirmacao) {
            return "redirect:/agendamento?erro=confirmacao";
        }

        Long clienteId;

        try {
            clienteId = Long.valueOf(clienteIdSessao.toString());
        } catch (NumberFormatException e) {
            return "redirect:/login?necessario";
        }

        Veiculo veiculoSelecionado = veiculosRepository
                .findByIdAndCliente_Id(veiculoId, clienteId)
                .orElse(null);

        if (veiculoSelecionado == null) {
            return "redirect:/agendamento?erro=veiculo";
        }

        String veiculo = veiculoSelecionado.getMarca()
                + " " + veiculoSelecionado.getModelo();

        String placa = veiculoSelecionado.getPlaca();


        try {

            DateTimeFormatter formatoData =
                    DateTimeFormatter.ofPattern("dd/MM/uuuu")
                            .withResolverStyle(ResolverStyle.STRICT);

            LocalDate data = LocalDate.parse(dataTexto, formatoData);

            LocalTime horario = LocalTime.parse(horarioTexto);
            List<LocalTime> horariosPermitidos = List.of(
                    LocalTime.of(8, 0),
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 0),
                    LocalTime.of(11, 0),
                    LocalTime.of(13, 0),
                    LocalTime.of(14, 0),
                    LocalTime.of(15, 0),
                    LocalTime.of(16, 0),
                    LocalTime.of(17, 0)
            );

            if (!horariosPermitidos.contains(horario)) {
                return "redirect:/agendamento?erro=horario";
            }

            if (agendamentosService.horarioOcupado(data, horario)) {
                return "redirect:/agendamento?erro=horario";
            }

            if (data.equals(LocalDate.now())
                    && horario.isBefore(LocalTime.now())) {
                return "redirect:/agendamento?erro=horario";
            }

            if (data.isBefore(LocalDate.now())) {
                return "redirect:/agendamento?erro=data";
            }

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

            Integer formaPagamento = switch (pagamento) {
                case "1" -> 1;
                case "2" -> 2;
                case "3" -> 3;
                default -> null;
            };

            if (formaPagamento == null) {
                return "redirect:/agendamento?erro=pagamento";
            }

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
    @GetMapping("/agendamento/horarios")
    @ResponseBody
    public List<String> consultarHorariosDisponiveis(
            @RequestParam("data") String dataTexto,
            HttpSession session) {

        if (session.getAttribute("clienteId") == null) {
            return List.of();
        }

        try {

            LocalDate data = LocalDate.parse(dataTexto);

            if (data.isBefore(LocalDate.now())) {
                return List.of();
            }

            List<LocalTime> horariosDisponiveis = List.of(
                    LocalTime.of(8, 0),
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 0),
                    LocalTime.of(11, 0),
                    LocalTime.of(13, 0),
                    LocalTime.of(14, 0),
                    LocalTime.of(15, 0),
                    LocalTime.of(16, 0),
                    LocalTime.of(17, 0)
            );

            List<String> statusOcupados = List.of(
                    "AGENDADO",
                    "EM_ANDAMENTO"
            );

            List<Agendamentos> agendamentosDoDia =
                    agendamentosService.listarPorDataEStatus(
                            data,
                            statusOcupados
                    );

            List<LocalTime> horariosOcupados =
                    agendamentosDoDia.stream()
                            .map(Agendamentos::getHorario)
                            .toList();

            LocalTime horarioAtual = LocalTime.now();

            return horariosDisponiveis.stream()

                    .filter(horario -> !horariosOcupados.contains(horario))

                    .filter(horario ->
                            !data.equals(LocalDate.now())
                                    || horario.isAfter(horarioAtual)
                    )

                    .map(horario ->
                            horario.format(
                                    DateTimeFormatter.ofPattern("HH:mm")
                            )
                    )

                    .toList();

        } catch (DateTimeParseException e) {
            return List.of();
        }
    }
}
