
package com.br.estetickelite.Controller;

import com.br.estetickelite.Model.Clientes;
import com.br.estetickelite.Repository.ClientesRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final ClientesRepository clientesRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public LoginController(
            ClientesRepository clientesRepository,
            BCryptPasswordEncoder passwordEncoder) {

        this.clientesRepository = clientesRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String abrirLoginCliente() {
        return "login";
    }

    @PostMapping("/login")
    public String autenticar(
            @RequestParam("email") String email,
            @RequestParam("senha") String senha,
            HttpSession session) {

        email = email.trim().toLowerCase();

        Clientes cliente = clientesRepository
                .findByEmail(email)
                .orElse(null);

        if (cliente == null
                || !Boolean.TRUE.equals(cliente.getAtivo())
                || cliente.getSenha() == null
                || !passwordEncoder.matches(
                senha,
                cliente.getSenha())) {

            return "redirect:/login?erro";
        }


        session.setAttribute("clienteId", cliente.getId());
        session.setAttribute("clienteNome", cliente.getNome());

        return "redirect:/";
    }

    @GetMapping("/teste-sessao")
    public String testeSessao(
            HttpSession session,
            Model model) {

        Object clienteId = session.getAttribute("clienteId");
        Object clienteNome = session.getAttribute("clienteNome");

        if (clienteId == null) {
            return "redirect:/login?erro";
        }

        model.addAttribute("clienteId", clienteId);
        model.addAttribute("clienteNome", clienteNome);

        return "teste-sessao";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}
