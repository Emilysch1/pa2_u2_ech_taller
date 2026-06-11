package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.repository.CuidadanoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CiudadanoRepositoryImpl implements CuidadanoRepository{

     @Inject
    private EntityManager em;

 
    @Override
    public void crear(Ciudadano ciudadano) {
        this.em.persist(ciudadano);
       
    }

}
