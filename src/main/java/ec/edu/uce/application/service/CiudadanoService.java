package ec.edu.uce.application.service;


import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.repository.CuidadanoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CiudadanoService {

    @Inject
    private CuidadanoRepository ciudadanoRepository;

    public void guardar(Ciudadano ciudadano) {
        this.ciudadanoRepository.crear(ciudadano);
    }


    

}
