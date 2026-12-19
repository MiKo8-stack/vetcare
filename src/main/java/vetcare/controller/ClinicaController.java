package vetcare.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import vetcare.dao.ConsultaDAO;
import vetcare.dao.MascotaDAO;
import vetcare.dao.PropietarioDAO;
import vetcare.model.Consulta;
import vetcare.model.EstadoMascota;
import vetcare.model.Mascota;
import vetcare.model.Propietario;

public class ClinicaController {
    private final MascotaDAO mascotaDAO;
    private final PropietarioDAO propietarioDAO;
    private final ConsultaDAO consultaDAO;

    public ClinicaController(ConsultaDAO consultaDAO, MascotaDAO mascotaDAO, PropietarioDAO propietarioDAO) {
        this.consultaDAO = consultaDAO;
        this.mascotaDAO = mascotaDAO;
        this.propietarioDAO = propietarioDAO;
    }

    /***
     * 
     * 
     * Propietarios: registrar uno xxxxx
     * listar los existentes xxxxx
     * Mascotas: registrar, xxxxx
     * listar todas, xxxxx
     * filtrar por estado, xxxxx
     * cambiar el estado xxxxx
     * eliminar. xxxxx
     * Consultas: registrar xxxxx
     * listar xxxxx
     * buscar por chip xxxxx
     * calcular facturación total. xxxxx
     * 
     */

    // Propietario,

    // Registrar propietario
    public boolean añadirPropietario(String nombre, String dni, String telefono) {
        // Si el nombre o el DNI o el teléfono no existe, retornamos falso,
        if (nombre == null || nombre.isBlank() || dni == null || dni.isBlank()
                || propietarioDAO.buscarpordni(dni) == null || telefono == null
                || telefono.isBlank()) {
            return false;
        }
        Propietario nuevo = new Propietario(dni, nombre, telefono);
        propietarioDAO.añadirPropietario(nuevo);
        return true;
    }

    // Listar Propietarios
    public List<Propietario> listarPropietario() {
        return propietarioDAO.listarPropietario();
    }

    // Buscar por DNI
    // Buscar por DNI
    public Propietario buscarPropietarioPorDni(String dni) {
        if (dni == null || dni.isBlank()) {
            return null;
        }
        return propietarioDAO.buscarpordni(dni);
    }

    // Mascotas

    // Registrar Mascotas
    public boolean añadirMascota(String chip, String nombre, String especie, LocalDate fechaNacimiento,
            Propietario propietario) {
        if (chip == null || chip.isBlank()) {
            return false;
        }
        Mascota mascotaChip = mascotaDAO.buscarporChip(chip);

        if (propietario == null || propietarioDAO.buscarpordni(propietario.getdni()) == null || mascotaChip != null
                || nombre == null || nombre.isBlank()
                || especie == null || especie.isBlank() || fechaNacimiento == null
                || fechaNacimiento.isAfter(LocalDate.now())) {
            return false;
        }
        Mascota nuevo = new Mascota(chip, nombre, especie, fechaNacimiento, EstadoMascota.INGRESADO, propietario);
        mascotaDAO.añadirMascota(nuevo);
        return true;
    }

    // Listar Mascotas
    public List<Mascota> listarMascotas() {
        return mascotaDAO.listarMascotas();
    }

    // Filtrar por Estado
    public List<Mascota> filtrarPorEstado(EstadoMascota estadoMascota) {
        List<Mascota> mascotaEstado = new ArrayList<>();
        for (Mascota mascota : mascotaDAO.listarMascotas()) {
            if (mascota.getEstadoMascota() == estadoMascota) {
                mascotaEstado.add(mascota);
            }
        }
        return mascotaEstado;
    }

    // Cambiar el estado
    public boolean cambiarEstadMascotas(String chip, EstadoMascota estadoMascota) {
        Mascota EMascota = mascotaDAO.buscarporChip(chip);
        if (EMascota == null) {
            return false;
        }
        if (EMascota.getEstadoMascota() == estadoMascota) {
            return false;
        }
        Mascota mascotacambiada = EMascota.conEstado(estadoMascota);
        return mascotaDAO.actualizar(mascotacambiada);
    }

    // Eliminar
    public boolean eliminarMascota(String chip) {
        Mascota mascota = mascotaDAO.buscarporChip(chip);
        if (mascota == null) {
            return false;
        }
        if (mascota.getEstadoMascota() != EstadoMascota.ALTA_MEDICA) {
            return false;
        }
        return mascotaDAO.eliminarChip(chip);
    }

    // Consultas

    // Listar
    public List<Consulta> listarConsulta() {
        return consultaDAO.listarConsulta();
    }

    // registrar
    public boolean añadirConsulta(LocalDate fecha, int id, double importe, Mascota mascota, String motivo) {
        if (mascota == null) {
            return false;
        }

        Mascota mascotaChip = mascotaDAO.buscarporChip(mascota.getChip());
        if (mascotaChip == null) {
            return false;
        }
        if (id < 0 || importe <= 0.0 || mascotaChip.getEstadoMascota() == EstadoMascota.ALTA_MEDICA || motivo == null
                || motivo.isBlank() || fecha == null || fecha.isAfter(LocalDate.now())
                || fecha.isBefore(mascotaChip.getFechaNacimiento())) {
            return false;
        }

        Consulta nuevo = new Consulta(fecha, id, importe, mascotaChip, motivo);
        consultaDAO.añadirConsulta(nuevo);
        return true;
    }

    // Buscar por Chip
    public List<Consulta> buscarporChipConsultas(String chip) {

        List<Consulta> consultasPorChip = new ArrayList<>();

        for (Consulta consulta : consultaDAO.listarConsulta()) {

            if (consulta.getMascota().getChip().equals(chip)) {
                consultasPorChip.add(consulta);
            }
        }
        return consultasPorChip;
    }

    // FacturaTotal
    public double calcularFacturaTotal() {
        double facturatotal = 0;
        for (Consulta consulta : consultaDAO.listarConsulta()) {
            facturatotal += consulta.getImporte();
        }
        return facturatotal;
    }

    public Mascota buscarPorChip(String chip) {

        for (Mascota mascota : mascotaDAO.listarMascotas()) {

            if (mascota.getChip().equalsIgnoreCase(chip)) {
                return mascota;
            }
        }

        return null;
    }
}
