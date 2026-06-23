package ec.edu.uce;

import java.math.BigDecimal;
import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;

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
        private CuentaBancariaService cuentaBancariaService;

        @Inject
        private TransferenciaService transferenciaService;

        @Override
        public int run(String... args) {

            System.out.println(" *** INICIO *** ");

            // 1. CREAR Y GUARDAR LAS NUEVAS CUENTAS 5 Y 6
            CuentaBancaria cuenta5 = new CuentaBancaria();
            cuenta5.setNumeroCuenta("005");
            cuenta5.setSaldo(new BigDecimal("1500"));
            cuentaBancariaService.guardar(cuenta5);

            CuentaBancaria cuenta6 = new CuentaBancaria();
            cuenta6.setNumeroCuenta("006");
            cuenta6.setSaldo(new BigDecimal("400"));
            cuentaBancariaService.guardar(cuenta6);

            // 2. BUSCAR LAS CUENTAS POR SUS NUEVOS IDS (5 y 6)
            CuentaBancaria c5 = cuentaBancariaService.buscarPorId(5);
            CuentaBancaria c6 = cuentaBancariaService.buscarPorId(6);

            System.out.println("CUENTAS REGISTRADAS");
            System.out.println("Cuenta " + c5.getNumeroCuenta() + " -> Saldo: $" + c5.getSaldo());
            System.out.println("Cuenta " + c6.getNumeroCuenta() + " -> Saldo: $" + c6.getSaldo());

            System.out.println("REALIZANDO TRANSFERENCIA...");
            System.out.println("Origen: Cuenta " + c5.getNumeroCuenta());
            System.out.println("Destino: Cuenta " + c6.getNumeroCuenta());
            System.out.println("Monto: $300");

            // 3. EJECUTAR TRANSFERENCIA (Aquí dentro se le asigna la fecha y hora actual)
            transferenciaService.transferir(5, 6, new BigDecimal("300"));

            // 4. OBTENER SALDOS ACTUALIZADOS DESDE LA BD
            CuentaBancaria origen = cuentaBancariaService.buscarPorId(5);
            CuentaBancaria destiny = cuentaBancariaService.buscarPorId(6);

            System.out.println("TRANSFERENCIA EXITOSA");

            System.out.println("SALDOS ACTUALIZADOS");
            System.out.println("Cuenta " + origen.getNumeroCuenta() + " -> $" + origen.getSaldo());
            System.out.println("Cuenta " + destiny.getNumeroCuenta() + " -> $" + destiny.getSaldo());

            System.out.println("*** FIN ***");

            return 0;
        }
    }
}