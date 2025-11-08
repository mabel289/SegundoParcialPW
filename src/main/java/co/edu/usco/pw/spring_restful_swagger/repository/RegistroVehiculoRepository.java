package co.edu.usco.pw.spring_restful_swagger.repository;

import co.edu.usco.pw.spring_restful_swagger.model.RegistroVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroVehiculoRepository extends JpaRepository<RegistroVehiculo, Long> {
    List<RegistroVehiculo> findByHoraSalidaIsNull();
    List<RegistroVehiculo> findByPlaca(String placa);
}
