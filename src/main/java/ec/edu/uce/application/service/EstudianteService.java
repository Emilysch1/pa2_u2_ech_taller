package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {
        this.estudianteRepository.crear(estudiante);
    }

    public Estudiante buscarPorId(Integer id) {
        
        Estudiante e = this.estudianteRepository.seleccionarPorId(id);

        if (e != null) {
            System.out.println("Encontrado: " + e.getNombre() + " " + e.getApellido());
        } else {
            System.out.println("No se encontro ningun estudiante con el ID " + id);
        }

        return e;
    }

    public void actualizar(Integer id, String nuevoNombre) {
        Estudiante e = this.estudianteRepository.seleccionarPorId(id);
        if (e != null) {
            e.setNombre(nuevoNombre); // Cambia el nombre internamente
            this.estudianteRepository.actualizar(e); // Guarda el cambio
        } else {
            System.out.println("No se pudo actualizar: estudiante no encontrado.");
        }
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }
}