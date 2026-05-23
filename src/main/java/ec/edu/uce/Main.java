package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) {

            System.out.println("--- Iniciando Pruebas de Estudiantes ---");
            // Listar Estudiante
            estudianteService.listarTodos();
            // Buscar por nombre
            estudianteService.consultarPorNombre("Angelita");
            // Buscar por cedula
            estudianteService.consultarPorCedula("1234567890");

            return 0;
        }
    }
}