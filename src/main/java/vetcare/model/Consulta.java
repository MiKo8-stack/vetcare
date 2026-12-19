package vetcare.model;

import java.time.LocalDate;

public final class Consulta {

    private final int id;
    private final Mascota mascota;
    private final LocalDate fecha;
    private final String motivo;
    private final double importe;

    public Consulta(LocalDate fecha, int id, double importe, Mascota mascota, String motivo) {
        this.fecha = fecha;
        this.id = id;
        this.importe = importe;
        this.mascota = mascota;
        this.motivo = motivo;
    }

    public int getId() {
        return id;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getImporte() {
        return importe;
    }

}
