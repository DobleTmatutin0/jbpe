package ar.edu.unpsjb.jbpe.model.dto.ejemplar;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ar.edu.unpsjb.jbpe.model.dto.GermoplasmaColectadoDTO;
import ar.edu.unpsjb.jbpe.model.dto.PersonaDTO;
import ar.edu.unpsjb.jbpe.model.dto.SectorDTO;
import ar.edu.unpsjb.jbpe.model.dto.SitioDeRecoleccionDTO;
import ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO;
import ar.edu.unpsjb.jbpe.model.dto.taxon.NombreEspecieDTO;
import ar.edu.unpsjb.jbpe.model.enumeration.EstadoEjemplar;
import ar.edu.unpsjb.jbpe.model.enumeration.Procedencia;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EjemplarDTO {

	private Integer id;

	//chequear formato?? A-...
	private String adquisicionId;

	@Valid
	private NombreEspecieDTO taxonActual;

	private EstadoEjemplar estadoActual;

	@Valid
	@NotNull(message = "Especificar el recolector es obligatorio (not NULL)")
	private PersonaDTO recolectadoPor;

	@NotNull(message = "La fecha de recoleccion es obligatoria (not NULL)")
	private LocalDate fechaDeRecoleccion;

	@Valid
	@NotNull(message = "El sitio de recoleccion es obligatorio (not NULL)")
	private SitioDeRecoleccionDTO sitioDeRecoleccion;

	private Procedencia procedencia;

	//@NotNull(message = "")
	private List<@Valid GermoplasmaColectadoDTO> germoplasmasColectados = new ArrayList<>();

	private List<@Valid EventoDTO> eventos = new ArrayList<>();

	private String observaciones;

	@Valid
	private SectorDTO sectorActual;

	private Integer accesionId;

	private String nombreOriginal;

	private String nombreActual;

	private String nombreVulgar;


	// ##############################
	// Class Methods
	// ##############################

	public EjemplarDTO(
    Integer id,
    String adquisicionId,
    NombreEspecieDTO taxonActual,
    EstadoEjemplar estadoActual,
    PersonaDTO recolectadoPor,
    LocalDate fechaDeRecoleccion,
    SitioDeRecoleccionDTO sitioDeRecoleccion,
    Procedencia procedencia,
    String observaciones,
    SectorDTO sectorActual,
    Integer accesionId,
    String nombreOriginal,
    String nombreActual,
    String nombreVulgar
	) {
    this.id = id;
    this.adquisicionId = adquisicionId;
    this.taxonActual = taxonActual;
    this.estadoActual = estadoActual;
    this.recolectadoPor = recolectadoPor;
    this.fechaDeRecoleccion = fechaDeRecoleccion;
    this.sitioDeRecoleccion = sitioDeRecoleccion;
    this.procedencia = procedencia;
    this.observaciones = observaciones;
    this.sectorActual = sectorActual;
    this.accesionId = accesionId;
    this.nombreOriginal = nombreOriginal;
    this.nombreActual = nombreActual;
    this.nombreVulgar = nombreVulgar;

    this.germoplasmasColectados = new ArrayList<>();
    this.eventos = new ArrayList<>();
	}
}
