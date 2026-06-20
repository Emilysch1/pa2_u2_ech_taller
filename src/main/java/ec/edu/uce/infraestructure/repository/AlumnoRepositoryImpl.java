package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AlumnoRepositoryImpl implements AlumnoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void guardar(Alumno alumno) {
        this.em.persist(alumno);
    }

}
