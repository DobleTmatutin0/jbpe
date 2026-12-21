package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.enumeration.RazonDeDesaccesion;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class EventoDesaccesionDTO extends EventoDTO {
    private Integer id;

    @NotNull(message = "El motivo de desaccesion es obligatorio (NOT NULL)")
    private RazonDeDesaccesion motivo;

    // ########################
    // Class Methods
    // ########################

    public EventoDesaccesionDTO(
        Long idBase,
        TipoDeEvento tipoDeEvento,
        LocalDate fecha,
        PersonaDTO realizadoPor,
        String observaciones,
        Integer id,
        RazonDeDesaccesion motivo
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.motivo = motivo;
    }
}
