package ar.edu.unpsjb.jbpe.business.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoIngresoDTO;
import ar.edu.unpsjb.jbpe.model.entity.EventoIngreso;

@Repository

public interface EventoIngresoRepository extends JpaRepository<EventoIngreso, Integer> {
    // Default JpaRepository methods

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoIngresoDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id, p.nombre, p.apellido, p.tipoDePersona
            ),
            ev.observaciones,
            ei.id,
            ei.fechaDeDonacion,
            dp.id,
            dp.nombre,
            dp.apellido,
            dp.tipoDePersona
        )
        FROM EventoIngreso AS ei
            JOIN ei.evento AS ev
            LEFT JOIN ev.realizadoPor AS p
            LEFT JOIN ei.donadoPor AS dp
        WHERE ev.id = :eventoId
        """)
    Optional<EventoIngresoDTO> findDTOByEventoId(
        @Param("eventoId") Long eventoId
    );
}
