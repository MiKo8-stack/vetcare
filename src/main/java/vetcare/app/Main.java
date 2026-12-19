
package vetcare.app;

import java.time.LocalDate;
import java.util.Scanner;

import vetcare.controller.ClinicaController;
import vetcare.dao.ConsultaDAO;
import vetcare.dao.ConsultaDAOMemoria;
import vetcare.dao.MascotaDAO;
import vetcare.dao.MascotaDAOMemoria;
import vetcare.dao.PropietarioDAO;
import vetcare.dao.PropietarioDAOMemoria;
import vetcare.model.Mascota;
import vetcare.model.Propietario;
import vetcare.view.VistaConsola;

public class Main {

    public static void main(String[] args) {

        // MODEL
        MascotaDAO mascotaDAO = new MascotaDAOMemoria();
        ConsultaDAO consultaDAO = new ConsultaDAOMemoria();
        PropietarioDAO propietarioDAO = new PropietarioDAOMemoria();

        // CONTROLADOR
        ClinicaController controlador =
                new ClinicaController(consultaDAO, mascotaDAO, propietarioDAO);

        // Cargar datos de prueba
        cargarDatosDeEjemplo(controlador);

        // VISTA
        VistaConsola vc = new VistaConsola(controlador, new Scanner(System.in));
        vc.iniciar();
    }

    private static void cargarDatosDeEjemplo(ClinicaController controlador) {

        // PROPIETARIOS
        controlador.añadirPropietario("Jeremías García", "12345678A", "600123456");
        controlador.añadirPropietario("Laura Pérez", "23456789B", "611234567");
        controlador.añadirPropietario("Carlos López", "34567890C", "622345678");

        Propietario propietario1 = controlador.buscarPropietarioPorDni("12345678A");
        Propietario propietario2 = controlador.buscarPropietarioPorDni("23456789B");
        Propietario propietario3 = controlador.buscarPropietarioPorDni("34567890C");

        // MASCOTAS
        controlador.añadirMascota(
                "CHIP001", "Jeremías", "Perro",
                LocalDate.of(2020, 5, 12), propietario1
        );

        controlador.añadirMascota(
                "CHIP002", "Luna", "Gato",
                LocalDate.of(2022, 8, 20), propietario2
        );

        controlador.añadirMascota(
                "CHIP003", "Rocky", "Perro",
                LocalDate.of(2019, 3, 15), propietario3
        );

        // BUSCAR MASCOTAS
        Mascota mascota1 = controlador.buscarPorChip("CHIP001");
        Mascota mascota2 = controlador.buscarPorChip("CHIP002");
        Mascota mascota3 = controlador.buscarPorChip("CHIP003");

        // CONSULTAS
        controlador.añadirConsulta(
                LocalDate.of(2022, 12, 12),
                1, 22.11, mascota1, "Vacunación"
        );

        controlador.añadirConsulta(
                LocalDate.of(2023, 1, 15),
                2, 35.50, mascota2, "Revisión general"
        );

        controlador.añadirConsulta(
                LocalDate.of(2023, 2, 10),
                3, 45.00, mascota3, "Problemas digestivos"
        );
    }
}
