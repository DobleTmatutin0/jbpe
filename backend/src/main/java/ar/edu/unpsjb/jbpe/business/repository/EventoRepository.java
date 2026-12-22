package ar.edu.unpsjb.jbpe.business.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO;
import ar.edu.unpsjb.jbpe.model.entity.Evento;

@Repository

public interface EventoRepository extends JpaRepository<Evento, Long> {
    // Default JpaRepository methods

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id,
                p.nombre,
                p.apellido,
                p.tipoDePersona
            ),
            ev.observaciones
        )
        FROM Evento AS ev
            LEFT JOIN ev.ejemplar AS e
            LEFT JOIN ev.realizadoPor AS p
        ORDER BY ev.fecha DESC, ev.id DESC
    """)
    List<EventoDTO> findAllDTO();

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id,
                p.nombre,
                p.apellido,
                p.tipoDePersona
            ),
            ev.observaciones
        )
        FROM Evento AS ev
            LEFT JOIN ev.realizadoPor AS p
        WHERE ev.ejemplar.adquisicionId = :adquisicionId
        ORDER BY ev.fecha DESC, ev.id DESC
        """)
    List<EventoDTO> findAllDTOByAdquisicionId(
        @Param("adquisicionId") String adquisicionId
    );

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id,
                p.nombre,
                p.apellido,
                p.tipoDePersona
            ),
            ev.observaciones
        )
        FROM Evento AS ev
            LEFT JOIN ev.realizadoPor AS p
        WHERE ev.ejemplar.id = :ejemplarId
            AND NOT EXISTS (
                SELECT ev2.id
                FROM Evento AS ev2
                WHERE ev2.ejemplar.id = ev.ejemplar.id
                    AND ev2.tipoDeEvento = ev.tipoDeEvento
                    AND (
                        ev2.fecha > ev.fecha
                        OR (
                            ev2.fecha = ev.fecha
                            AND ev2.id > ev.id
                        )
                    )
            )
        ORDER BY ev.fecha DESC, ev.id DESC
        """)
    List<EventoDTO> findUltimosEventosByEjemplarId(
        @Param("ejemplarId") Integer ejemplarId
    );

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id, p.nombre, p.apellido, p.tipoDePersona
            ),
            ev.observaciones
        )
        FROM Evento AS ev
            JOIN ev.realizadoPor AS p
        WHERE ev.id = :eventoId
        """)
    Optional<EventoDTO> findDTOById(@Param("eventoId") Long eventoId);

}
