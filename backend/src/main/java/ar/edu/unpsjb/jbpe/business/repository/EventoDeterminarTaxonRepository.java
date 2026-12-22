package ar.edu.unpsjb.jbpe.business.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.evento.EventoDeterminarTaxonDTO;
import ar.edu.unpsjb.jbpe.model.entity.EventoDeterminarTaxon;

@Repository

public interface EventoDeterminarTaxonRepository extends JpaRepository<EventoDeterminarTaxon, Integer> {
    // Default JpaRepository methods

    @Query("""
        SELECT new ar.edu.unpsjb.jbpe.model.dto.evento.EventoDeterminarTaxonDTO(
            ev.id,
            ev.tipoDeEvento,
            ev.fecha,
            new ar.edu.unpsjb.jbpe.model.dto.PersonaDTO(
                p.id, p.nombre, p.apellido, p.tipoDePersona
            ),
            ev.observaciones,
            edt.id,
            tv,
            tn
        )
        FROM EventoDeterminarTaxon AS edt
            JOIN edt.evento AS ev
            JOIN ev.realizadoPor AS p
            LEFT JOIN edt.taxonViejo AS tv
            JOIN edt.taxonNuevo AS tn
        WHERE ev.id = :eventoId
        """)
    Optional<EventoDeterminarTaxonDTO> findDTOByEventoId(
        @Param("eventoId") Long eventoId
    );
}
