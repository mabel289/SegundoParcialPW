package co.edu.usco.pw.spring_restful_swagger.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipos_vehiculo")
@Data
public class TipoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String descripcion;
}
