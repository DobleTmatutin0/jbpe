package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.entity.Sector;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class EventoTrasplanteDTO extends EventoDTO {
    private Integer id;

    @NotNull(message = "El sector no puede ser nulo (NOT NULL)")
    private Sector sectorInicial;

    @Valid
    @NotNull(message = "Se debe indicar quien realizo el trasplante (NOT NULL)")
    private PersonaDTO trasplantadoPor;

    private String comoFuePlantadoEnPredio;

    // ##############################
    // Class Methods
    // ##############################

    public EventoTrasplanteDTO(
        Long idBase,
        TipoDeEvento tipoDeEvento,
        LocalDate fecha,
        PersonaDTO realizadoPor,
        String observaciones,
        Integer id,
        Sector sectorInicial,
        PersonaDTO trasplantadoPor,
        String comoFuePlantadoEnPredio
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.sectorInicial = sectorInicial;
        this.trasplantadoPor = trasplantadoPor;
        this.comoFuePlantadoEnPredio = comoFuePlantadoEnPredio;
    }
}
