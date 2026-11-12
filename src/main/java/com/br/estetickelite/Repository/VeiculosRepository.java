package com.br.estetickelite.Repository;

import com.br.estetickelite.Model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculosRepository
        extends JpaRepository<Veiculo, Long> {

    boolean existsByPlaca(String placa);
}