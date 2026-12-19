package vetcare.dao;

import java.util.List;

import vetcare.model.Propietario;

public interface PropietarioDAO {

    void añadirPropietario(Propietario propietario);
    List<Propietario> listarPropietario();
    Propietario buscarpordni(String dni);
}
