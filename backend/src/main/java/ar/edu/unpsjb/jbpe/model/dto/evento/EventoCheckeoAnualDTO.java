package ar.edu.unpsjb.jbpe.model.dto.evento;

import java.math.BigDecimal;
import java.time.LocalDate;

import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.enumeration.EstadoDeSaludDelEjemplar;
import ar.edu.unpsjb.jbpe.model.enumeration.TipoDeEvento;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class EventoCheckeoAnualDTO extends EventoDTO {
    private Integer id;

    @Digits(
        integer = 3,
        fraction = 3,
        message = "La altura debe tener como máximo 3 enteros y 3 decimales"
    )
    @DecimalMin(
        value = "0.000",
        message = "La altura no puede ser negativa"
    )
    private BigDecimal alturaEnCm;

    @Digits(
        integer = 3,
        fraction = 3,
        message = "El diámetro debe tener como máximo 3 enteros y 3 decimales"
    )
    @DecimalMin(
        value = "0.000",
        message = "El diámetro no puede ser negativo"
    )
    private BigDecimal diametroEnCm;

    @NotNull(message = "El estado de salud del ejemplar es obligatorio (NOT NULL)")
    private EstadoDeSaludDelEjemplar estadoDeSalud;

    private boolean florecio;

    private boolean fructifico;

    // ########################
    // Class Methods
    // ########################

    public EventoCheckeoAnualDTO(
        Long idBase,
        TipoDeEvento tipoDeEvento,
        LocalDate fecha,
        PersonaDTO realizadoPor,
        String observaciones,
        Integer id,
        BigDecimal alturaEnCm,
        BigDecimal diametroEnCm,
        EstadoDeSaludDelEjemplar estadoDeSalud,
        boolean florecio,
        boolean fructifico
    ) {
        super(idBase, tipoDeEvento, fecha, realizadoPor, observaciones);

        this.id = id;
        this.alturaEnCm = alturaEnCm;
        this.diametroEnCm = diametroEnCm;
        this.estadoDeSalud = estadoDeSalud;
        this.florecio = florecio;
        this.fructifico = fructifico;
    }
}
