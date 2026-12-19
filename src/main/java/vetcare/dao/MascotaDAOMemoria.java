package vetcare.dao;

import java.util.ArrayList;
import java.util.List;

import vetcare.model.Mascota;

public class MascotaDAOMemoria implements MascotaDAO {

    private final List<Mascota> mascotas = new ArrayList<>();

    @Override
    public void añadirMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }

    @Override
    public Mascota buscarporChip(String chip) {
        for (Mascota mascota : mascotas) {
            if (mascota.getChip().equalsIgnoreCase(chip)) {
                return mascota;
            }
        }
        return null;
    }

    @Override
    public boolean actualizar(Mascota mascota) {
        for (int i=0; i < this.mascotas.size(); i++ ) {
            if (this.mascotas.get(i).getChip().equalsIgnoreCase(mascota.getChip())) {
                this.mascotas.set(i, mascota);
                return true;
            }
        } 
        return false;
    }

    @Override
    public boolean eliminarChip(String chip) {
        for (int i=0; i < this.mascotas.size(); i++ ) {
            if (this.mascotas.get(i).getChip().equalsIgnoreCase(chip)) {
                this.mascotas.remove(i);
                return true;
            }
        } 
        return false;
    }

    @Override
    public List<Mascota> listarMascotas() {
        return new ArrayList<>(this.mascotas);
    }
}
