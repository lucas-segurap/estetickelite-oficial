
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

    // Prepara os dados do cliente antes de salvar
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

        // O restante do método continua igual.
    }

    // Salvar somente cliente
    public Clientes salvar(Clientes cliente) {

        prepararCliente(cliente);

        return clientesRepository.save(cliente);
    }

    // Salvar cliente e primeiro veículo juntos
    @Transactional
    public Clientes salvarComVeiculo(
            Clientes cliente,
            Veiculo veiculo) {

        // 1. Validar os dados do veículo
        veiculosService.validarVeiculo(veiculo);

        // 2. Verificar se a placa já está cadastrada
        if (veiculosRepository.existsByPlaca(veiculo.getPlaca())) {

            throw new IllegalArgumentException(
                    "Já existe um veículo cadastrado com essa placa."
            );
        }

        // 3. Preparar os dados do cliente
        prepararCliente(cliente);

        // 4. Salvar o cliente
        Clientes clienteSalvo =
                clientesRepository.save(cliente);

        // 5. Associar o veículo ao cliente
        veiculo.setCliente(clienteSalvo);

        // 6. Salvar o veículo
        veiculosRepository.save(veiculo);

        return clienteSalvo;
    }

    // Listar todos os clientes
    public List<Clientes> listarTodos() {
        return clientesRepository.findAll();
    }

    // Buscar cliente pelo ID
    public Optional<Clientes> buscarPorId(Long id) {
        return clientesRepository.findById(id);
    }

    // Verificar CPF
    public boolean cpfExiste(String cpf) {
        return clientesRepository.existsByCpf(cpf);
    }

    // Verificar e-mail
    public boolean emailExiste(String email) {
        return clientesRepository.existsByEmail(email);
    }

    // Excluir cliente
    public void excluir(Long id) {
        clientesRepository.deleteById(id);
    }
}
