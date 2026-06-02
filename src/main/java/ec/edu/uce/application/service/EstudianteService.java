package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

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
            System.out.println(
                    "Estudiante encontrado: " + "\n" + e.getId() + ": " + e.getNombre() + " " + e.getApellido());

        }
    }

    public void consultarPorCedula(String cedula) {
        Estudiante e = this.estudianteRepository.seleccionarPorCedula(cedula);
        if (e != null) {
            System.out.println(
                    "Estudiante encontrado: " + "\n" + e.getId() + ": " + e.getNombre() + " " + e.getApellido());
        } else {
            System.out.println("No se encontro ningun estudiante con la cedula " + cedula);
        }
    }

    public void consultarPorGenero(String genero) {
        for (Estudiante e : this.estudianteRepository.seleccionarPorGenero(genero)) {
            System.out.println(
                    "Estudiante (NamedQuery): " + e.getNombre() + " " + e.getApellido() + " - " + e.getGenero());
        }
    }

    public void consultarPorGeneroTyped(String genero) {
        for (Estudiante e : this.estudianteRepository.seleccionarPorGeneroTyped(genero)) {
            System.out.println(
                    "Estudiante (TypedNamedQuery): " + e.getNombre() + " " + e.getApellido() + " - " + e.getGenero());
        }
    }

    public void consultarPorRangoFecha(LocalDate inicio, LocalDate fin) {
        for (Estudiante e : this.estudianteRepository.seleccionarPorRangoFecha(inicio, fin)) {
            System.out.println("Estudiante (Rango Fecha): " + e.getNombre() + " " + e.getApellido() + " - "
                    + e.getFechaNacimiento());
        }

    }

    public void contarEstudiantes() {
        Long total = this.estudianteRepository.seleccionarContar();
        System.out.println("Total de estudiantes: " + total);
    }

    public void listarTodosNative() {
        for (Estudiante e : this.estudianteRepository.seleccionarTodosNative()) {
            System.out.println("Estudiante: " + e.getId() + ": " + e.getNombre() + " " + e.getApellido());
        }
    }

    public void listarTodosCriteria() {
        for (Estudiante e : this.estudianteRepository.seleccionarTodosCriteria()) {
            System.out.println("Estudiante: " + e);
        }
    }

    public void consultarPorNombreCriteria(String nombre) {
        for (Estudiante e : this.estudianteRepository.seleccionarPorNombreCriteria(nombre)) {
            System.out.println("Estudiante encontrado: " + e);
        }
    }

    public void consultarDinamicoCriteria(String nombre, String apellido) {
        for (Estudiante e : this.estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido)) {
            System.out.println("Estudiante encontrado: " + e);
        }
    }

}
