package vetcare.dao;

import java.util.List;

import vetcare.model.Consulta;

public interface ConsultaDAO {

    void añadirConsulta(Consulta consulta);
    List<Consulta> listarConsulta();
}
