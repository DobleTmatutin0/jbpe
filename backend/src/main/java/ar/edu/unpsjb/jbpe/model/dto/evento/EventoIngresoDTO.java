package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoPersona;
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
        Integer donadoPorId,
        String donadoPorNombre,
        String donadoPorApellido,
        TipoPersona donadoPorTipo
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.fechaDeDonacion = fechaDeDonacion;

        if (donadoPorId != null) {
            this.donadoPor = new PersonaDTO(
                donadoPorId,
                donadoPorNombre,
                donadoPorApellido,
                donadoPorTipo
            );
        }
    }
}
