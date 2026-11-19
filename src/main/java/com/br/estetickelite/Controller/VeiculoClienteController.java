package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Service.VeiculosService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VeiculoClienteController {

    private final VeiculosService veiculosService;

    public VeiculoClienteController(
            VeiculosService veiculosService) {

        this.veiculosService = veiculosService;
    }

    // Abrir cadastro de veículo do cliente
    @GetMapping("/cliente/veiculos/novo")
    public String abrirCadastro(
            HttpSession session,
            Model model) {

        // Verifica se o cliente está logado
        Long clienteId = (Long) session.getAttribute("clienteId");

        if (clienteId == null) {
            return "redirect:/login";
        }

        // Cria um veículo vazio para preencher o formulário
        model.addAttribute("veiculo", new Veiculo());

        return "cliente/veiculos/cadastro";
    }

    // Salvar veículo do cliente
    @PostMapping("/cliente/veiculos/salvar")
    public String salvar(
            @ModelAttribute("veiculo") Veiculo veiculo,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // Recupera o cliente que está logado
        Long clienteId = (Long) session.getAttribute("clienteId");

        if (clienteId == null) {
            return "redirect:/login";
        }

        try {

            // Salva o veículo vinculado ao cliente logado
            veiculosService.salvar(veiculo, clienteId);

            redirectAttributes.addFlashAttribute(
                    "mensagem",
                    "Veículo cadastrado com sucesso!"
            );

            return "redirect:/agendamento";

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    e.getMessage()
            );

            return "redirect:/cliente/veiculos/novo";
        }
    }
}