package ar.edu.unpsjb.jbpe.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.unpsjb.jbpe.model.dto.GermoplasmaColectadoDTO;
import ar.edu.unpsjb.jbpe.model.entity.GermoplasmaColectado;

@Repository

public interface GermoplasmaColectadoRepository extends JpaRepository<GermoplasmaColectado, Integer> {
    // Default JpaRepository methods

    @Query("""
            SELECT new ar.edu.unpsjb.jbpe.model.dto.GermoplasmaColectadoDTO(
                g.tipoDeGermoplasma,
                g.cantidad
            )
            FROM GermoplasmaColectado AS g
            WHERE g.ejemplar.adquisicionId = :adquisicionId
            """)
        List<GermoplasmaColectadoDTO> findGermoplasmasDTOByAdquisicionId(
            @Param("adquisicionId") String adquisicionId
        );
}
