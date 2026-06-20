package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Materia;

public interface MateriaRepository {

    public void guardar(Materia materia);

    Materia buscarMateria(Integer id);

}
