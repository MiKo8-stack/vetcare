package vetcare.model;

import java.time.LocalDate;

/**
 * Mascota es la clase que representa a una mascota en el sistema de
 * veterinaria. Contiene información relevante como el chip de identificación,
 * nombre, especie y fecha de nacimiento.
 */

public final class Mascota {
    private final String chip;
    private final String nombre;
    private final String especie;
    private final LocalDate fechaNacimiento;
    private final EstadoMascota estadoMascota;
    private final Propietario propietario;

    public Mascota(String chip, String nombre, String especie, LocalDate fechaNacimiento, EstadoMascota estadoMascota,
            Propietario propietario) {
        if (chip == null || chip.trim().isEmpty()) {
            throw new IllegalArgumentException("El chip no puede ser nulo o vacío.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }
        this.chip = chip;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.estadoMascota = estadoMascota;
        this.propietario = propietario;
    }

    public String getChip() {
        return chip;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public EstadoMascota getEstadoMascota() {
        return estadoMascota;
    }

    public Propietario getPropietario() {
        return propietario;
    }
    public final Mascota conEstado(EstadoMascota nuevoEstado){
        return new Mascota(chip, nombre, especie, fechaNacimiento, nuevoEstado, propietario);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mascota{");
        sb.append("chip=").append(chip);
        sb.append(", nombre=").append(nombre);
        sb.append(", especie=").append(especie);
        sb.append(", fechaNacimiento=").append(fechaNacimiento);
        sb.append(", estadoMascota=").append(estadoMascota);
        sb.append(", propietario=").append(propietario);
        sb.append('}');
        return sb.toString();
    }
}