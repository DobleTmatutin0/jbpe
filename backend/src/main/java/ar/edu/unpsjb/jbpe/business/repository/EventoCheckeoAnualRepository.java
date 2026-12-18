package ar.edu.unpsjb.jbpe.business.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoCheckeoAnualDTO;
import ar.edu.unpsjb.jbpe.model.entity.EventoCheckeoAnual;

@Repository

public interface EventoCheckeoAnualRepository extends JpaRepository<EventoCheckeoAnual, Integer> {
    // Default JpaRepository methods

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoCheckeoAnualDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id,
                p.nombre,
                p.apellido,
                p.tipoDePersona
            ),
            ev.observaciones,
            eca.id,
            eca.alturaEnCm,
            eca.diametroEnCm,
            eca.estadoDeSalud,
            eca.florecio,
            eca.fructifico
        )
        FROM EventoCheckeoAnual AS eca
            JOIN eca.evento AS ev
            LEFT JOIN ev.realizadoPor AS p
        WHERE ev.id = :eventoId
        """)
    Optional<EventoCheckeoAnualDTO> findDTOByEventoId(
        @Param("eventoId") Long eventoId
    );
}
