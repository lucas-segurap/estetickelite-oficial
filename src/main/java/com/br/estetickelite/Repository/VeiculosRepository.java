
package com.br.estetickelite.Repository;

import com.br.estetickelite.Model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VeiculosRepository
        extends JpaRepository<Veiculo, Long> {

    boolean existsByPlaca(String placa);

    List<Veiculo> findByClienteId(Long clienteId);

    Optional<Veiculo> findByPlacaAndClienteId(
            String placa,
            Long clienteId
    );

    Optional<Veiculo> findByIdAndCliente_Id(
            Long id,
            Long clienteId
    );
}
