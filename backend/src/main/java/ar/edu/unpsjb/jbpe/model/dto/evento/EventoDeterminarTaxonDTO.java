package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.entity.NombreEspecie;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class EventoDeterminarTaxonDTO extends EventoDTO {
    private Integer id;

    private NombreEspecie taxonViejo;

    @NotNull(message = "el taxon nuevo no puede ser null (NOT NULL)")
    private NombreEspecie taxonNuevo;


    // ##############################
    // Class Methods
    // ##############################

    public EventoDeterminarTaxonDTO(
        Long idBase,
        TipoDeEvento tipoDeEvento,
        LocalDate fecha,
        PersonaDTO realizadoPor,
        String observaciones,
        Integer id,
        NombreEspecie taxonViejo,
        NombreEspecie taxonNuevo
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.taxonViejo = taxonViejo;
        this.taxonNuevo = taxonNuevo;
    }
}
