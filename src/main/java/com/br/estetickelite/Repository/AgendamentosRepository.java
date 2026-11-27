package com.br.estetickelite.Repository;

import com.br.estetickelite.Model.Agendamentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface AgendamentosRepository
        extends JpaRepository<Agendamentos, Long> {

    List<Agendamentos> findByDataAndStatusIn(
            LocalDate data,
            List<String> status
    );

    boolean existsByDataAndHorarioAndStatusIn(
            LocalDate data,
            LocalTime horario,
            List<String> status
    );
}