
package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Service.VeiculosService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculosService veiculosService;

    public VeiculoController(VeiculosService veiculosService) {
        this.veiculosService = veiculosService;
    }

    private boolean estaAutenticado(HttpSession session) {
        return Boolean.TRUE.equals(
                session.getAttribute("adminLogado")
        );
    }

    @GetMapping("/novo")
    public String novo(
            Model model,
            HttpSession session) {

        if (!estaAutenticado(session)) {
            return "redirect:/admin/login";
        }

        model.addAttribute("veiculo", new Veiculo());
        model.addAttribute("clientes", veiculosService.listarClientes());

        return "veiculos/cadastroVeiculo";
    }

    @PostMapping("/salvar")
    public String salvar(
            @ModelAttribute Veiculo veiculo,
            @RequestParam Long clienteId,
            HttpSession session) {

        if (!estaAutenticado(session)) {
            return "redirect:/admin/login";
        }

        veiculosService.salvar(veiculo, clienteId);

        return "redirect:/veiculos/listar";
    }

    @GetMapping("/listar")
    public String listar(
            Model model,
            HttpSession session) {

        if (!estaAutenticado(session)) {
            return "redirect:/admin/login";
        }

        model.addAttribute(
                "veiculos",
                veiculosService.listarTodos()
        );

        return "veiculos/lista";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(
            @PathVariable Long id,
            HttpSession session) {

        if (!estaAutenticado(session)) {
            return "redirect:/admin/login";
        }

        veiculosService.excluir(id);

        return "redirect:/veiculos/listar";
    }
}
