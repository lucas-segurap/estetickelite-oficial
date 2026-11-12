
package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Service.VeiculosService;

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

    // Exibir formulário de cadastro
    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("veiculo", new Veiculo());
        model.addAttribute("clientes", veiculosService.listarClientes());

        return "veiculos/cadastro";
    }

    // Salvar veículo
    @PostMapping("/salvar")
    public String salvar(
            @ModelAttribute Veiculo veiculo,
            @RequestParam Long clienteId) {

        veiculosService.salvar(veiculo, clienteId);

        return "redirect:/veiculos/listar";
    }

    // Listar veículos
    @GetMapping("/listar")
    public String listar(Model model) {

        model.addAttribute("veiculos", veiculosService.listarTodos());

        return "veiculos/lista";
    }

    // Excluir veículo
    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        veiculosService.excluir(id);

        return "redirect:/veiculos/listar";
    }
}
