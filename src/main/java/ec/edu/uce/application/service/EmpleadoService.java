package ec.edu.uce.application.service;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;

    @Inject
    private CiudadanoService ciudadanoService;

    @Transactional // todo lo q esta ahi es una trnasaccion
    public void guardar(Empleado empleado) {
        /*Ciudadano c = new Ciudadano();
        c.setNombre("Mario");
        c.setFechaNacimiento(LocalDateTime.of(2000, 7, 9, 19, 30));
        this.ciudadanoService.guardar(c);
        c.setNombre("Luis");
        empleado.setCiudadano(c);*/
        this.empleadoRepository.crear(empleado);
    }

}
