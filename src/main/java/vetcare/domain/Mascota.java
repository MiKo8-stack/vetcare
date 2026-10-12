package vetcare.domain;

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

    public Mascota(String chip, String nombre, String especie, LocalDate fechaNacimiento) {
        if (chip == null || chip.trim().isEmpty()) {
            throw new IllegalArgumentException("El chip no puede ser nulo o vacío.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }
        this.chip = chip;
        this.nombre = nombre;
        if (especie == null || especie.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La especie no puede ser nula o vacía,debe ser una especie válida, ya que no se puede identificar sin ella  .");
        }
        this.especie = especie;
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser nula ni estar en el futuro.");
        }
        this.fechaNacimiento = fechaNacimiento;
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

    public String toString() {
        return "Mascota{" +
                "chip='" + chip + '\'' +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
}