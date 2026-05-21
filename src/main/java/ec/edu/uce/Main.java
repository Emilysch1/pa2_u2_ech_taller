package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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

            System.out.println("Conexion a base de datos");

            // 1. Guardar

            System.out.println("Insertando estudiante...");
            Estudiante estudiante = new Estudiante();

            estudiante.setNombre("Emi");
            estudiante.setApellido("Quimbita");
            estudiante.setGenero("Femenino");
            estudiante.setFechaNacimiento(LocalDate.of(2001, 6, 15));

            this.estudianteService.guardar(estudiante);

            Integer idGenerado = estudiante.getId();
            System.out.println("¡Estudiante guardado exitosamente con ID: " + idGenerado + "!");

            // 2. Buscar
            System.out.println("Buscando estudiante con ID " + idGenerado + "...");
            this.estudianteService.buscarPorId(idGenerado);

            // 3. Actualizar

            System.out.println("Actualizando nombre del estudiante...");
            this.estudianteService.actualizar(idGenerado, "Emilia Susana");

            System.out.println("Verificando actualizacion:");
            this.estudianteService.buscarPorId(idGenerado);

            // 4. Eliminar
            /*
             * System.out.println("Eliminando estudiante...");
             * this.estudianteService.eliminar(idGenerado);
             * 
             * System.out.println("Verificando eliminacion:");
             * this.estudianteService.buscarPorId(idGenerado);
             */

            return 0;
        }
    }
}