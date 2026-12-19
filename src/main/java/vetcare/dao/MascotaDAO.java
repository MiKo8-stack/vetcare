package vetcare.dao;

import java.util.List;

import vetcare.model.Mascota;

public interface MascotaDAO {
    void añadirMascota(Mascota mascota);
    Mascota buscarporChip(String chip);
    boolean actualizar(Mascota mascota);
    boolean eliminarChip(String chip);
    List<Mascota> listarMascotas();
}
