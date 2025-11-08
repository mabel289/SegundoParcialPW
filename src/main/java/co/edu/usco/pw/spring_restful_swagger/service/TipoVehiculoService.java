package co.edu.usco.pw.spring_restful_swagger.service;

import co.edu.usco.pw.spring_restful_swagger.model.TipoVehiculo;
import co.edu.usco.pw.spring_restful_swagger.repository.TipoVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TipoVehiculoService {

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    public List<TipoVehiculo> listarTodos() {
        return tipoVehiculoRepository.findAll();
    }

    public Optional<TipoVehiculo> buscarPorId(Long id) {
        return tipoVehiculoRepository.findById(id);
    }

    public TipoVehiculo guardar(TipoVehiculo tipoVehiculo) {
        return tipoVehiculoRepository.save(tipoVehiculo);
    }

    public void eliminar(Long id) {
        tipoVehiculoRepository.deleteById(id);
    }
}

