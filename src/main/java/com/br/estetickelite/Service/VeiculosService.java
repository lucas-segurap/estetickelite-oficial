
package com.br.estetickelite.Service;

import com.br.estetickelite.Model.Veiculo;
import com.br.estetickelite.Model.Clientes;
import com.br.estetickelite.Repository.VeiculosRepository;
import com.br.estetickelite.Repository.ClientesRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculosService {

    private final VeiculosRepository veiculosRepository;
    private final ClientesRepository clientesRepository;

    public VeiculosService(
            VeiculosRepository veiculosRepository,
            ClientesRepository clientesRepository) {

        this.veiculosRepository = veiculosRepository;
        this.clientesRepository = clientesRepository;
    }

    // Validar os dados do veículo
    public void validarVeiculo(Veiculo veiculo) {

        if (veiculo.getPlaca() == null ||
                veiculo.getPlaca().isBlank()) {

            throw new IllegalArgumentException(
                    "A placa é obrigatória."
            );
        }

        String placa = veiculo.getPlaca()
                .trim()
                .toUpperCase();

        if (!placa.matches("^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$")) {
            throw new IllegalArgumentException(
                    "A placa deve seguir o formato ABC1D23."
            );
        }

        if (veiculo.getMarca() == null ||
                veiculo.getMarca().isBlank()) {

            throw new IllegalArgumentException(
                    "A marca é obrigatória."
            );
        }

        if (veiculo.getModelo() == null ||
                veiculo.getModelo().isBlank()) {

            throw new IllegalArgumentException(
                    "O modelo é obrigatório."
            );
        }

        if (veiculo.getAno() == null ||
                veiculo.getAno() < 1900 ||
                veiculo.getAno() > 2099) {

            throw new IllegalArgumentException(
                    "Informe um ano válido."
            );
        }

        if (veiculo.getCor() == null ||
                veiculo.getCor().isBlank()) {

            throw new IllegalArgumentException(
                    "A cor é obrigatória."
            );
        }

        veiculo.setPlaca(placa);
        veiculo.setMarca(veiculo.getMarca().trim());
        veiculo.setModelo(veiculo.getModelo().trim());
        veiculo.setCor(veiculo.getCor().trim());
    }

    // Cadastrar veículo
    public Veiculo salvar(Veiculo veiculo, Long clienteId) {

        validarVeiculo(veiculo);

        if (clienteId == null) {
            throw new IllegalArgumentException(
                    "Selecione um cliente."
            );
        }

        if (veiculosRepository.existsByPlaca(veiculo.getPlaca())) {
            throw new IllegalArgumentException(
                    "Já existe um veículo cadastrado com essa placa."
            );
        }

        Clientes cliente = clientesRepository.findById(clienteId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Cliente não encontrado."
                        )
                );

        veiculo.setCliente(cliente);

        return veiculosRepository.save(veiculo);
    }

    // Listar todos os veículos
    public List<Veiculo> listarTodos() {
        return veiculosRepository.findAll();
    }

    // Listar clientes para o formulário
    public List<Clientes> listarClientes() {
        return clientesRepository.findAll();
    }

    // Excluir veículo
    public void excluir(Long id) {

        if (!veiculosRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Veículo não encontrado."
            );
        }

        veiculosRepository.deleteById(id);
    }
}
