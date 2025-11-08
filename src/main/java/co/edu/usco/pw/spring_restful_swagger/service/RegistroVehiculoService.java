package co.edu.usco.pw.spring_restful_swagger.service;

import co.edu.usco.pw.spring_restful_swagger.model.RegistroVehiculo;
import co.edu.usco.pw.spring_restful_swagger.repository.RegistroVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class RegistroVehiculoService {

    @Autowired
    private RegistroVehiculoRepository registroVehiculoRepository;

    public List<RegistroVehiculo> listarTodos() {
        return registroVehiculoRepository.findAll();
    }

    public List<RegistroVehiculo> listarVehiculosEnParqueadero() {
        return registroVehiculoRepository.findByHoraSalidaIsNull();
    }

    public Optional<RegistroVehiculo> buscarPorId(Long id) {
        return registroVehiculoRepository.findById(id);
    }

    public List<RegistroVehiculo> buscarPorPlaca(String placa) {
        return registroVehiculoRepository.findByPlaca(placa);
    }

    public RegistroVehiculo guardar(RegistroVehiculo registroVehiculo) {
        return registroVehiculoRepository.save(registroVehiculo);
    }

    public void eliminar(Long id) {
        registroVehiculoRepository.deleteById(id);
    }

    public RegistroVehiculo actualizarUbicacion(Long id, String nuevaUbicacion) {
        Optional<RegistroVehiculo> registro = registroVehiculoRepository.findById(id);
        if (registro.isPresent()) {
            RegistroVehiculo registroActualizado = registro.get();
            registroActualizado.setUbicacion(nuevaUbicacion);
            return registroVehiculoRepository.save(registroActualizado);
        }
        return null;
    }

    public RegistroVehiculo registrarSalida(Long id) {
        Optional<RegistroVehiculo> registro = registroVehiculoRepository.findById(id);
        if (registro.isPresent()) {
            RegistroVehiculo registroActualizado = registro.get();
            registroActualizado.setHoraSalida(LocalTime.now());
            return registroVehiculoRepository.save(registroActualizado);
        }
        return null;
    }
}

