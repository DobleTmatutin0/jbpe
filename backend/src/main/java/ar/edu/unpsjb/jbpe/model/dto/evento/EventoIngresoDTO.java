package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class EventoIngresoDTO extends EventoDTO {
    private Integer id;

    private LocalDate fechaDeDonacion;

    @Valid
    private PersonaDTO donadoPor;

    // ##############################
    // Class Methods
    // ##############################

    public EventoIngresoDTO(
        Long idBase,
        TipoDeEvento tipoDeEvento,
        LocalDate fecha,
        PersonaDTO realizadoPor,
        String observaciones,
        Integer id,
        LocalDate fechaDeDonacion,
        PersonaDTO donadoPor
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.fechaDeDonacion = fechaDeDonacion;
        this.donadoPor = donadoPor;
    }
}
