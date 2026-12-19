package vetcare.dao;

import java.util.ArrayList;
import java.util.List;

import vetcare.model.Consulta;

public class ConsultaDAOMemoria implements ConsultaDAO {
    private final List<Consulta> consultas = new ArrayList<>();

    @Override
    public void añadirConsulta(Consulta consulta) {
        this.consultas.add(consulta);
    }

    @Override
    public List<Consulta> listarConsulta() {
        return new ArrayList<>(consultas);
    }

}
