package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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

        @Inject
        private EmpleadoService empleadoService;

        @Override
        public int run(String... args) {

            System.out.println("--- Iniciando ---");

            Ciudadano c = new Ciudadano();
            c.setNombre("Pedro");
            c.setFechaNacimiento(LocalDateTime.of(20, 7, 9, 19, 30));
            // this.ciudadanoService.guardar(c);

            Empleado e = new Empleado();
            e.setCiudadano(c);
            e.setSalario(null);
            e.setFechaIngreso(LocalDateTime.now());

            this.empleadoService.guardar(e);

            System.out.println("--- Finalizando ---");

            return 0;
        }
    }
}