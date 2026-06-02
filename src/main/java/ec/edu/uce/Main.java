package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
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

            estudianteService.listarTodosCriteria();

            estudianteService.consultarPorNombreCriteria("Emily");
            // consulta de esyudiante amenos q uno de ellos sea nulos

            estudianteService.consultarDinamicoCriteria("Emily", null);
            estudianteService.consultarDinamicoCriteria(null, "Chango");
            estudianteService.consultarDinamicoCriteria("Emily", "Chango");
            estudianteService.consultarDinamicoCriteria(null, null);

            return 0;
        }
    }
}