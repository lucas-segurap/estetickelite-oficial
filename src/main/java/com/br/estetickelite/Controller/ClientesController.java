package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Clientes;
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

    // Abrir página de cadastro
    @GetMapping("/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("cliente", new Clientes());

        return "cadastro";
    }

    // Salvar cadastro do cliente
    @PostMapping("/cadastro")
    public String salvar(

            @ModelAttribute("cliente") Clientes cliente,

            @RequestParam("confirmarSenha")
            String confirmarSenha,

            Model model,

            RedirectAttributes redirectAttributes) {

        // Verificar senha
        if (cliente.getSenha() == null
                || cliente.getSenha().isBlank()) {

            return erroCadastro(
                    model,
                    cliente,
                    "A senha é obrigatória."
            );
        }

        // Confirmar senha
        if (!cliente.getSenha().equals(confirmarSenha)) {

            return erroCadastro(
                    model,
                    cliente,
                    "As senhas não coincidem."
            );
        }

        // Verificar CPF
        if (cliente.getCpf() == null
                || cliente.getCpf().isBlank()) {

            return erroCadastro(
                    model,
                    cliente,
                    "O CPF é obrigatório."
            );
        }

        if (clientesService.cpfExiste(cliente.getCpf())) {

            return erroCadastro(
                    model,
                    cliente,
                    "Este CPF já está cadastrado."
            );
        }

        // Verificar e-mail
        if (cliente.getEmail() == null
                || cliente.getEmail().isBlank()) {

            return erroCadastro(
                    model,
                    cliente,
                    "O e-mail é obrigatório."
            );
        }

        if (clientesService.emailExiste(cliente.getEmail())) {

            return erroCadastro(
                    model,
                    cliente,
                    "Este e-mail já está cadastrado."
            );
        }

        // Salvar somente o cliente
        clientesService.salvar(cliente);

        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Cadastro realizado com sucesso!"
        );

        return "redirect:/login?sucesso";
    }

    // Exibir erros no cadastro
    private String erroCadastro(
            Model model,
            Clientes cliente,
            String mensagem) {

        model.addAttribute("cliente", cliente);

        model.addAttribute(
                "erroCadastro",
                mensagem
        );

        return "cadastro";
    }

    // Listar clientes
    @GetMapping("/clientes/listar")
    public String listar(Model model) {

        List<Clientes> clientes =
                clientesService.listarTodos();

        model.addAttribute("clientes", clientes);

        return "clientes/lista";
    }
}