
package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Clientes;
import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Service.ClientesService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ClientesController {

    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("cliente", new Clientes());
        model.addAttribute("veiculo", new Veiculo());

        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String salvar(

            @ModelAttribute("cliente") Clientes cliente,

            @ModelAttribute("veiculo") Veiculo veiculo,

            @RequestParam("confirmarSenha") String confirmarSenha,

            Model model,

            RedirectAttributes redirectAttributes) {

        if (cliente.getSenha() == null
                || cliente.getSenha().isBlank()) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "A senha é obrigatória."
            );
        }

        if (!cliente.getSenha().equals(confirmarSenha)) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "As senhas não coincidem."
            );
        }

        if (cliente.getCpf() == null
                || cliente.getCpf().isBlank()) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "O CPF é obrigatório."
            );
        }

        if (clientesService.cpfExiste(cliente.getCpf())) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "Este CPF já está cadastrado."
            );
        }

        if (cliente.getEmail() == null
                || cliente.getEmail().isBlank()) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "O e-mail é obrigatório."
            );
        }

        if (clientesService.emailExiste(cliente.getEmail())) {

            return erroCadastro(
                    model, cliente, veiculo,
                    "Este e-mail já está cadastrado."
            );
        }

        clientesService.salvarComVeiculo(cliente, veiculo);

        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Cadastro realizado com sucesso!"
        );

        return "redirect:/login?sucesso";
    }

    private String erroCadastro(
            Model model,
            Clientes cliente,
            Veiculo veiculo,
            String mensagem) {

        model.addAttribute("cliente", cliente);
        model.addAttribute("veiculo", veiculo);
        model.addAttribute("erroCadastro", mensagem);

        return "cadastro";
    }

    @GetMapping("/clientes/listar")
    public String listar(Model model) {

        List<Clientes> clientes =
                clientesService.listarTodos();

        model.addAttribute("clientes", clientes);

        return "clientes/lista";
    }
}
