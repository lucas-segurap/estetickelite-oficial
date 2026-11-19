
package com.br.estetickelite.Service;

import com.br.estetickelite.Model.Clientes;
import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Repository.ClientesRepository;
import com.br.estetickelite.Repository.VeiculosRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClientesService {

    private final ClientesRepository clientesRepository;
    private final VeiculosRepository veiculosRepository;
    private final VeiculosService veiculosService;
    private final BCryptPasswordEncoder passwordEncoder;

    public ClientesService(
            ClientesRepository clientesRepository,
            VeiculosRepository veiculosRepository,
            VeiculosService veiculosService,
            BCryptPasswordEncoder passwordEncoder) {

        this.clientesRepository = clientesRepository;
        this.veiculosRepository = veiculosRepository;
        this.veiculosService = veiculosService;
        this.passwordEncoder = passwordEncoder;
    }

    private void prepararCliente(Clientes cliente) {

        if (cliente.getEmail() != null) {
            cliente.setEmail(
                    cliente.getEmail().trim().toLowerCase()
            );
        }

        if (cliente.getSenha() == null
                || cliente.getSenha().isBlank()) {

            throw new IllegalArgumentException(
                    "A senha do cliente é obrigatória."
            );
        }

        // Criptografa a senha antes de salvar
        if (!cliente.getSenha().matches("^\\$2[aby]\\$\\d{2}\\$.{53}$")) {

            cliente.setSenha(
                    passwordEncoder.encode(cliente.getSenha())
            );
        }
    }

    public Clientes salvar(Clientes cliente) {

        prepararCliente(cliente);

        return clientesRepository.save(cliente);
    }

    @Transactional
    public Clientes salvarComVeiculo(
            Clientes cliente,
            Veiculo veiculo) {

        veiculosService.validarVeiculo(veiculo);

        if (veiculosRepository.existsByPlaca(veiculo.getPlaca())) {

            throw new IllegalArgumentException(
                    "Já existe um veículo cadastrado com essa placa."
            );
        }

        prepararCliente(cliente);

        Clientes clienteSalvo =
                clientesRepository.save(cliente);

        veiculo.setCliente(clienteSalvo);

        veiculosRepository.save(veiculo);

        return clienteSalvo;
    }

    public List<Clientes> listarTodos() {
        return clientesRepository.findAll();
    }

    public Optional<Clientes> buscarPorId(Long id) {
        return clientesRepository.findById(id);
    }

    public boolean cpfExiste(String cpf) {
        return clientesRepository.existsByCpf(cpf);
    }

    public boolean emailExiste(String email) {
        return clientesRepository.existsByEmail(email);
    }

    public void excluir(Long id) {
        clientesRepository.deleteById(id);
    }
}
