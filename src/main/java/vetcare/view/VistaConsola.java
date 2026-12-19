
package vetcare.view;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;

import vetcare.controller.ClinicaController;
import vetcare.model.Consulta;
import vetcare.model.EstadoMascota;
import vetcare.model.Mascota;
import vetcare.model.Propietario;

public class VistaConsola {

    private final ClinicaController controlador;
    private final Scanner scanner;

    public VistaConsola(ClinicaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    // Métodos auxiliares para leer de manera segura

    private String leerTexto(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());

        return texto;
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);

        while (!scanner.hasNextInt()) {
            System.out.print("Debe ser un numero entero. " + mensaje);
            scanner.nextLine();
        }

        int valor = scanner.nextInt();
        scanner.nextLine();

        return valor;
    }

    private double leerDecimal(String mensaje) {
        System.out.print(mensaje);

        while (!scanner.hasNextDouble()) {
            System.out.print("Debe ser un valor con decimales. " + mensaje);
            scanner.nextLine();
        }

        double valor = scanner.nextDouble();
        scanner.nextLine();

        return valor;
    }

    private LocalDate leerFecha() {
        System.out.println("¿La fecha es hoy? (s/n)");
        String resp = scanner.nextLine().trim();

        if (resp.equalsIgnoreCase("s")) {
            return LocalDate.now();
        }

        int año = leerEntero("Año        :");
        int mes = leerEntero("Mes (1-12) :");

        while (mes < 1 || mes > 12) {
            mes = leerEntero("Mes no válido. Mes (1-12) :");
        }

        YearMonth añoMes = YearMonth.of(año, mes);
        int diasMes = añoMes.lengthOfMonth();

        int diaMes = leerEntero("Día (1-%d) : ".formatted(diasMes));

        while (diaMes < 1 || diaMes > diasMes) {
            diaMes = leerEntero("Día no válido. Día (1-%d) : ".formatted(diasMes));
        }

        return LocalDate.of(año, mes, diaMes);
    }

    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Opción [1-5, 0 para finalizar] : ");

            switch (opcion) {
                case 1 -> listarMascotas(); // xx
                case 2 -> filtrarPorEstado(); // xx
                case 3 -> añadirMascota(); // xx
                case 4 -> cambiarEstadMascotas(); // xx
                case 5 -> eliminarMascota(); // xx
                case 6 -> listarPropietario(); // xx
                case 7 -> añadirPropietario(); // xx
                case 8 -> listarConsulta(); // xx
                case 9 -> añadirConsulta(); // xx
                case 10 -> buscarporChipConsultas(); // xx
                case 11 -> calcularFacturaTotal(); // xx
                case 0 -> System.out.println("Cerrando VetCare. Hasta la vista!");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }
        // Calcular Factura Total
    private void calcularFacturaTotal() {
        double Facturatotal = controlador.calcularFacturaTotal();
        System.out.println("Tu factura total es de " + Facturatotal + " €");
    }

    // Añadir Consulta
    private void añadirConsulta() {

        System.out.println("\n---- NUEVA CONSULTA ----");
        LocalDate fechaConsulta = leerFecha();
        int id = leerEntero("ID                  :");
        double importe = leerDecimal("Importe                :");

        String chip = leerTexto("Chip de la mascota: ");
        Mascota mascota = controlador.buscarPorChip(chip);

        String motivo = leerTexto("Motivo                 :");

        if (controlador.añadirConsulta(fechaConsulta, id, importe, mascota, motivo)) {

            System.out.println("\nConsulta registrada correctamente");

        } else {
            System.out.println("\nNo se ha podido registrar la consulta.");
        }
    }

    // Buscar Consultas por Chip
    private void buscarporChipConsultas() {
        listarMascotas();
        String chip = leerTexto("Chip: ");
        List<Consulta> consultas = controlador.buscarporChipConsultas(chip);
        if (!consultas.isEmpty()) {
            mostrarTablaConsulta(consultas);
        } else {
            System.out.println("\nNo se han encontrado consultas para ese chip.");
        }
    }
    // Añadir Propietario

    private void añadirPropietario() {
        System.out.println("\n---- NUEVO PROPIETARIO ----");

        String nombre = leerTexto("Nombre                    : ");
        String dni = leerTexto("DNI                  : ");
        String telefono = leerTexto("Teléfono                 : ");

        String dniUpper = dni.trim().toUpperCase();
        if (controlador.añadirPropietario(nombre, dniUpper, telefono)) {

            System.out.println("\n Propietario registrado correctamente");

        } else {
            System.out.println("""
                    ---------------------------------------------------------
                    Ha habido un problema al registrar al propietario. Revise:

                    - El nombre no debe estar vacío.
                    - El DNI no debe estar vacío.
                    - El Teléfono no debe estar vacío.
                    ---------------------------------------------------------
                    """);
        }
    }

    // Eliminar Mascotas
    private void eliminarMascota() {
        listarMascotas();
        String chip = leerTexto("Chip de la mascota que quiere eliminar:   ");

        if (controlador.eliminarMascota(chip)) {
            System.out.println("Mascota eliminado con éxito");
        } else {
            System.out.println("No se ha podido eliminar la mascota");
        }
    }


    // Cambiar Estado Mascotas
    private boolean cambiarEstadMascotas() {
        listarMascotas();

        // 1. Pedir el chip
        String chip = leerTexto("Chip de la mascota que quiere cambiar:  ");
        // 2. Pedir el nuevo estado y guardarlo
        EstadoMascota nuevEstadoMascota = leerEstado();
        // 3. Llamar al controlador y comprobar el resultado
        if (controlador.cambiarEstadMascotas(chip, nuevEstadoMascota)) {
            System.out.println("Estado modificado con éxito");
        } else {
            System.out.println("No se ha podido modificar el Estado");
        }
        return true;
    }

    // Añadir Mascotas

    private void añadirMascota() {
        System.out.println("\n---- NUEVA MASCOTA ----");

        String chip = leerTexto("Chip                    : ");
        String nombre = leerTexto("Nombre                  : ");
        String especie = leerTexto("Especie                 : ");
        LocalDate fechaNacimiento = leerFecha();

        // Muestra los propietarios y pide su DNI para asignarlo a la mascota
        listarPropietario();

        String dniPropietario = leerTexto("DNI del propietario : ");

        Propietario propietario = controlador.buscarPropietarioPorDni(dniPropietario);

        if (propietario == null) {
            System.out.println("No existe un propietario con el DNI indicado.");
            return;
        }

        if (controlador.añadirMascota(
                chip, nombre, especie, fechaNacimiento, propietario)) {

            System.out.println("\nMascota registrada correctamente.");

        } else {
            System.out.println("""
                    ---------------------------------------------------------
                    Ha habido un problema al registrar la mascota. Revise:

                    - El chip no debe estar vacío ni repetido.
                    - El nombre y la especie no deben estar vacíos.
                    - La fecha de nacimiento debe ser correcta.
                    - Debe tener un propietario existente.
                    ---------------------------------------------------------
                    """);
        }
    }

    // Listar Propietario

    private void listarPropietario() {
        List<Propietario> propietarios = controlador.listarPropietario();
        mostrarTablaPropietario(propietarios);
    }

    // Listar Mascotas

    private void listarMascotas() {
        List<Mascota> mascotas = controlador.listarMascotas();
        mostrarTablaMascotas(mascotas);
    }

    // Listar Consultas

    private void listarConsulta() {
        List<Consulta> consultas = controlador.listarConsulta();
        mostrarTablaConsulta(consultas);
    }

    // Casos del estado

    private EstadoMascota leerEstado() {
        int opcion;

        do {
            System.out.println("1. INGRESADO");
            System.out.println("2. EN_OBSERVACION");
            System.out.println("3. ALTA_MEDICA");

            opcion = leerEntero("Seleccione un estado: ");

            switch (opcion) {
                case 1 -> {
                    return EstadoMascota.INGRESADO;
                }
                case 2 -> {
                    return EstadoMascota.EN_OBSERVACION;
                }
                case 3 -> {
                    return EstadoMascota.ALTA_MEDICA;
                }
                default -> System.out.println("Opción no válida");
            }

        } while (true);
    }

    // Listar por Estado

    private void filtrarPorEstado() {
        listarMascotas();

        System.out.println(
                "Elige el estado de la Mascota : 1 -> Ingresado, 2 -> En Observación, 3 -> Alta Médica");

        List<Mascota> estadoMascotas = controlador.filtrarPorEstado(leerEstado());

        mostrarTablaMascotas(estadoMascotas);
    }

    // Mostrar tabla de consultas

    private void mostrarTablaConsulta(List<Consulta> consultas) {

        if (consultas.isEmpty()) {
            System.out.println("Todavía no hay registrada ninguna consulta.");

        } else {
            System.out.print(
                    """
                            ---- Listado de consultas ----
                            %-14s%-30s%-15s%-15s%-10s
                            """.formatted(
                            "ID",
                            "MASCOTA",
                            "FECHA",
                            "MOTIVO",
                            "IMPORTE"));

            for (Consulta consulta : consultas) {
                System.out.println(
                        "%-14d%-30s%-15s%-15s%-10.2f".formatted(
                                consulta.getId(),
                                consulta.getMascota().getNombre(),
                                consulta.getFecha(),
                                consulta.getMotivo(),
                                consulta.getImporte()));
            }
        }

        System.out.println();
    }

    // Mostrar tabla de propietarios

    private void mostrarTablaPropietario(List<Propietario> propietarios) {

        if (propietarios.isEmpty()) {
            System.out.println("Todavía no hay registrado ningún propietario.");

        } else {
            System.out.print(
                    """
                            ---- Listado de propietarios ----
                            %-14s%-30s%-15s
                            """.formatted(
                            "DNI",
                            "NOMBRE",
                            "TELÉFONO"));

            for (Propietario propietario : propietarios) {
                System.out.println(
                        "%-14s%-30s%-15s".formatted(
                                propietario.getdni(),
                                propietario.getNombre(),
                                propietario.getTelefono()));
            }
        }

        System.out.println();
    }

    // Mostrar tabla de mascotas

    private void mostrarTablaMascotas(List<Mascota> mascotas) {

        if (mascotas.isEmpty()) {
            System.out.println("Todavía no hay registrada ninguna mascota.");

        } else {
            System.out.print(
                    """
                            ---- Listado de Mascotas ----
                            %-14s%-30s%-15s%-20s%-20s%-15s
                            """.formatted(
                            "CHIP",
                            "NOMBRE",
                            "ESPECIE",
                            "ESTADO",
                            "PROPIETARIO",
                            "FECHANACIMIENTO"));

            for (Mascota mascota : mascotas) {
                System.out.println(
                        "%-14s%-30s%-15s%-20s%-20s%-15s".formatted(
                                mascota.getChip(),
                                mascota.getNombre(),
                                mascota.getEspecie(),
                                mascota.getEstadoMascota(),
                                mascota.getPropietario().getNombre(),
                                mascota.getFechaNacimiento()));
            }
        }

        System.out.println();
    }

    private void mostrarMenu() {
        System.out.print(
                """
                        =========== VetCare 2.0 ========
                        1. Listar Mascotas
                        2. Listar Mascotas por Estado
                        3. Registrar Mascotas
                        4. Cambiar Estado de Mascotas
                        5. Eliminar Mascotas
                        6. Listar Propietario
                        7. Registrar Propietario
                        8. Listar Consultas
                        9. Registrar Consultas
                        10. Buscar Consultas por Chip
                        11. Calcular Factura Total
                        0. Salir
                        """);
    }
}
