package ar.edu.unpsjb.jbpe.business.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoDesaccesionDTO;
import ar.edu.unpsjb.jbpe.model.entity.EventoDesaccesion;

@Repository

public interface EventoDesaccesionRepository extends JpaRepository<EventoDesaccesion, Integer> {
    // Default JpaRepository methods

    @Query("""
           SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDesaccesionDTO(
               ev.id,
               ev.tipoDeEvento,
               ev.fecha,
               new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                   p.id, p.nombre, p.apellido, p.tipoDePersona
               ),
               ev.observaciones,
               ed.id,
               ed.motivo
           )
           FROM EventoDesaccesion AS ed
               JOIN ed.evento AS ev
               JOIN ev.realizadoPor AS p
           WHERE ev.id = :eventoId
           """)
       Optional<EventoDesaccesionDTO> findDTOByEventoId(
           @Param("eventoId") Long eventoId
       );
}
