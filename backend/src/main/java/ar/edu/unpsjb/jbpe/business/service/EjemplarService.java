package ar.edu.unpsjb.jbpe.business.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ar.edu.unpsjb.jbpe.business.repository.EjemplarRepository;
import ar.edu.unpsjb.jbpe.business.repository.EventoRepository;
import ar.edu.unpsjb.jbpe.business.repository.GermoplasmaColectadoRepository;
import ar.edu.unpsjb.jbpe.business.repository.PersonaRepository;
import ar.edu.unpsjb.jbpe.business.repository.SitioDeRecoleccionRepository;
import ar.edu.unpsjb.jbpe.model.dto.GermoplasmaColectadoDTO;
import ar.edu.unpsjb.jbpe.model.dto.ejemplar.EjemplarCreateDTO;
import ar.edu.unpsjb.jbpe.model.dto.ejemplar.EjemplarDTO;
import ar.edu.unpsjb.jbpe.model.dto.ejemplar.EjemplarMinDTO;
import ar.edu.unpsjb.jbpe.model.dto.evento.EventoDTO;
import ar.edu.unpsjb.jbpe.model.entity.Ejemplar;
import ar.edu.unpsjb.jbpe.model.entity.GermoplasmaColectado;

@Service

public  class EjemplarService {
    private final EjemplarRepository ejemplarRepository;
    private final PersonaRepository personaRepository;
    private final SitioDeRecoleccionRepository sitioDeRecoleccionRepository;
    private final GermoplasmaColectadoRepository germoplasmaColectadoRepository;
    private final EventoRepository eventoRepository;

    public EjemplarService(
        EjemplarRepository ejemplarRepository,
        PersonaRepository personaRepository,
        SitioDeRecoleccionRepository sitioDeRecoleccionRepository,
        GermoplasmaColectadoRepository germoplasmaColectadoRepository,
        EventoRepository eventoRepository
    ) {
        this.ejemplarRepository = ejemplarRepository;
        this.personaRepository = personaRepository;
        this.sitioDeRecoleccionRepository = sitioDeRecoleccionRepository;
        this.germoplasmaColectadoRepository = germoplasmaColectadoRepository;
        this.eventoRepository = eventoRepository;
    }

    public List<EjemplarMinDTO> findAll() {
        List<EjemplarMinDTO> result = ejemplarRepository.getAllDTO();
        return result;
    }

    public EjemplarDTO findByAdquisicionId(String anAdquisicionId) {
        EjemplarDTO result = ejemplarRepository.findDTOByAdqisicionId(anAdquisicionId);
        if (result == null) {
            return null;
        }

        List<EventoDTO> eventos = eventoRepository.findUltimosEventosByEjemplarId(result.getId());
        result.setEventos(eventos);

        List<GermoplasmaColectadoDTO> germoplasmas = germoplasmaColectadoRepository.findGermoplasmasDTOByAdquisicionId(anAdquisicionId);
        result.setGermoplasmasColectados(germoplasmas);
        // agregar resto del procedimiento
        return result;
    }

    @Transactional
    public Integer save(EjemplarCreateDTO anEjemplarDTO) {
        Ejemplar ejemplarToSave = new Ejemplar();

        ejemplarToSave.setRecolectadoPor(personaRepository.getReferenceById(anEjemplarDTO.getRecolectadoPorId()));
        ejemplarToSave.setFechaDeRecoleccion(anEjemplarDTO.getFechaDeRecoleccion());
        ejemplarToSave.setSitioDeRecoleccion(sitioDeRecoleccionRepository.getReferenceById(anEjemplarDTO.getSitioDeRecoleccionId()));
        ejemplarToSave.setProcedencia(anEjemplarDTO.getProcedencia());
        ejemplarToSave.setObservaciones(anEjemplarDTO.getObservaciones());

        Ejemplar savedEjemplar = ejemplarRepository.save(ejemplarToSave);

        if (anEjemplarDTO.getGermplasmasColectados() != null) {
            for (GermoplasmaColectadoDTO germoplasmaColectadoDTO : anEjemplarDTO.getGermplasmasColectados()) {
                GermoplasmaColectado germoplasmaToSave = new GermoplasmaColectado();

                germoplasmaToSave.setEjemplar(savedEjemplar);
                germoplasmaToSave.setTipoDeGermoplasma(germoplasmaColectadoDTO.getTipoDeGermoplasma());
                // germoplasmaToSave.setCantidad(germoplasmaColectadoDTO.getCantidad());

                germoplasmaColectadoRepository.save(germoplasmaToSave);
            }
        }

        return savedEjemplar.getId();
    }
}
