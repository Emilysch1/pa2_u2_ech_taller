package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaRepositoryImpl implements MateriaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void guardar(Materia materia) {
        this.em.persist(materia);
    }

    @Override
    public Materia buscarMateria(Integer id) {
        Materia materia = this.em.find(Materia.class, id);
        if (materia != null && materia.getAlumnos() != null) {
            materia.getAlumnos().size();
        }

        return materia;
    }

}
