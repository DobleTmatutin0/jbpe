package ar.edu.unpsjb.jbpe.business.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoTrasplanteDTO;
import ar.edu.unpsjb.jbpe.model.entity.EventoTrasplante;

public interface EventoTrasplanteRepository extends JpaRepository<EventoTrasplante, Integer> {
    // Default JpaRepository methods

    @Query("""
            SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoTrasplanteDTO(
                ev.id,
                ev.tipoDeEvento,
                ev.fecha,
                new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                    p.id, p.nombre, p.apellido, p.tipoDePersona
                ),
                ev.observaciones,
                et.id,
                s,
                new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                    tp.id, tp.nombre, tp.apellido, tp.tipoDePersona
                ),
                et.comoFuePlantadoEnPredio
            )
            FROM EventoTrasplante AS et
                JOIN et.evento AS ev
                JOIN ev.realizadoPor AS p
                JOIN et.sectorInicial AS s
                JOIN et.trasplantadoPor AS tp
            WHERE ev.id = :eventoId
            """)
        Optional<EventoTrasplanteDTO> findDTOByEventoId(
            @Param("eventoId") Long eventoId
        );
}
