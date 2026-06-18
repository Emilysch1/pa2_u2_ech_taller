package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Pedido;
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
        private ClienteService clienteService;

        @Override
        public int run(String... args) {

            System.out.println("--- Iniciando ---");

            Cliente cl = new Cliente();
            cl.setNombre("Emily");
            cl.setCedula("1727368019");

            Pedido p = new Pedido();
            p.setTotal(Double.valueOf(10));
            p.setCliente(cl);
            p.setFecha(LocalDate.of(2026, 07, 8));

            
            Pedido p1 = new Pedido();
            p1.setTotal(Double.valueOf(100));
            p1.setCliente(cl);
            p1.setFecha(LocalDate.of(2026, 6, 5));

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p);
            pedidos.add(p1);

            cl.setPedidos(pedidos);

            this.clienteService.guardar(cl);

            System.out.println("--- Finalizando ---");

            return 0;
        }
    }
}