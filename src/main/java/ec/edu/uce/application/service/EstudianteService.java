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
            e.setNombre(nuevoNombre); 
            this.estudianteRepository.actualizar(e); 
        } else {
            System.out.println("No se pudo actualizar: estudiante no encontrado.");
        }
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    public void listarTodos() {
        for (Estudiante e : this.estudianteRepository.seleccionarTodos()) {
            System.out.println(e.getId() + ": " + e.getNombre() + " " + e.getApellido());
        }
    }

    public void consultarPorNombre(String nombre) {
        for (Estudiante e : this.estudianteRepository.seleccionarPorNombre(nombre)) {
            System.out.println("Estudiante encontrado: " + "\n" + e.getId() + ": " + e.getNombre() + " " + e.getApellido());
            
        }
    }

    public void consultarPorCedula(String cedula) {
        Estudiante e = this.estudianteRepository.seleccionarPorCedula(cedula);
        if (e != null) {
            System.out.println("Estudiante encontrado: " + "\n" + e.getId() + ": " + e.getNombre() + " " + e.getApellido());
        } else {
            System.out.println("No se encontro ningun estudiante con la cedula " + cedula);
        }
    }
}