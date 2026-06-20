package ec.edu.uce;

import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Materia;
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
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;

        @Override
        public int run(String... args) {

            System.out.println("--- Iniciando ---");

            /*
             * Alumno a1 = new Alumno();
             * a1.setNombre("Emily");
             * 
             * Materia m1 = new Materia();
             * m1.setNombre("P.Avanzada");
             * m1.setNumeroCreditos(4);
             * 
             * Materia m2 = new Materia();
             * m2.setNombre("P.web");
             * m2.setNumeroCreditos(6);
             * 
             * List listmaterias = List.of(m1, m2);
             * 
             * a1.setMaterias(listmaterias);
             * 
             * this.alumnoService.guardar(a1);
             */

            Materia m3 = new Materia();
            m3.setNombre("P.Distribuida");
            m3.setNumeroCreditos(8);

            /*
             * Alumno a2 = new Alumno();
             * a2.setNombre("David");
             * a2.setMaterias(List.of(m3));
             * this.alumnoService.guardar(a2);
             * 
             * Alumno a3 = new Alumno();
             * a3.setNombre("Carlos");
             * a3.setMaterias(List.of(m3));
             * this.alumnoService.guardar(a3);
             * 
             * m3.setAlumnos(List.of(a2, a3));
             * 
             * m3.setId(1);
             */
            // CONSULTAR una materia por su id

         System.out.println("--- Iniciando Consulta de Datos Existentes ---");
 
            Integer idABuscar = 2; 
            Materia materiaConsultada = this.materiaService.buscarMateria(idABuscar);
            
            if (materiaConsultada != null) {
                System.out.println("Materia encontrada: " + materiaConsultada.getNombre());
                System.out.println("Créditos: " + materiaConsultada.getNumeroCreditos());
                
                System.out.println("Lista de Alumnos inscritos:");
                for (Alumno alu : materiaConsultada.getAlumnos()) {
                    System.out.println(" -> Alumno: " + alu.getNombre());
                }
            } else {
                System.out.println("No se encontró la materia con ID: " + idABuscar + " en las tablas.");
            }

            System.out.println("--- Finalizando ---");
            return 0;
        }
    }
}