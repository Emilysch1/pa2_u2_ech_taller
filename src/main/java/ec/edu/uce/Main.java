package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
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
        private CiudadanoService ciudadanoService;

        @Override
        public int run(String... args) {

            System.out.println("--- Iniciando ---");

            Ciudadano c = new Ciudadano();
            c.setNombre("Juan");
            c.setFechaNacimiento(LocalDateTime.now());

            this.ciudadanoService.guardar(c);

            System.out.println("--- Finalizando ---");


            return 0;
        }
    }
}