package vetcare.dao;

import java.util.ArrayList;
import java.util.List;

import vetcare.model.Propietario;

public class PropietarioDAOMemoria implements PropietarioDAO {
    private final List<Propietario> propietarios = new ArrayList<>();

    @Override
    public void añadirPropietario(Propietario propietario) {
        this.propietarios.add(propietario);
    }

    @Override
    public List<Propietario> listarPropietario() {
        return new ArrayList<>(propietarios);
    }

    @Override
    public Propietario buscarpordni(String dni) {
        for (Propietario prop : propietarios) {
            if (prop.getdni().equalsIgnoreCase(dni)) {
                return prop;
            }
        }
        return null;
    }

}
