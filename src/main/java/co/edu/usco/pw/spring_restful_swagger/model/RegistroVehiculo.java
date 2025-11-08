package co.edu.usco.pw.spring_restful_swagger.model;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalTime;


@Entity
@Table(name = "registros_vehiculo")
@Data
public class RegistroVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(max = 6)
    private String placa;

    @Column(nullable = false)
    private LocalTime horaEntrada;

    private LocalTime horaSalida;

    @Column(nullable = false)
    @Pattern(regexp = "^[A-Za-z]-\\d{1,3}$", 
             message = "La ubicación debe tener el formato: A-1, B-23, C-456")
    private String ubicacion;

    @ManyToOne
    @JoinColumn(name = "tipo_vehiculo_id", nullable = false)
    private TipoVehiculo tipoVehiculo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario registradoPor;
}
