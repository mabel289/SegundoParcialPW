package co.edu.usco.pw.spring_restful_swagger.config;

import co.edu.usco.pw.spring_restful_swagger.model.Rol;
import co.edu.usco.pw.spring_restful_swagger.model.TipoVehiculo;
import co.edu.usco.pw.spring_restful_swagger.model.Usuario;
import co.edu.usco.pw.spring_restful_swagger.repository.RolRepository;
import co.edu.usco.pw.spring_restful_swagger.repository.TipoVehiculoRepository;
import co.edu.usco.pw.spring_restful_swagger.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crear roles si no existen
        createRoleIfNotFound("ADMINISTRADOR");
        createRoleIfNotFound("ACOMODADOR");
        createRoleIfNotFound("CLIENTE");

        // Crear usuario administrador
        if (usuarioRepository.findByUsername("admin").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNombre("Administrador");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("ADMINISTRADOR").get());
            admin.setRoles(roles);

            usuarioRepository.save(admin);
        }

        // Crear usuario acomodador
        if (usuarioRepository.findByUsername("acomodador").isEmpty()) {
            Usuario acomodador = new Usuario();
            acomodador.setUsername("acomodador");
            acomodador.setPassword(passwordEncoder.encode("acomodador123"));
            acomodador.setNombre("Acomodador");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("ACOMODADOR").get());
            acomodador.setRoles(roles);

            usuarioRepository.save(acomodador);
        }

        // Crear usuario cliente
        if (usuarioRepository.findByUsername("cliente").isEmpty()) {
            Usuario cliente = new Usuario();
            cliente.setUsername("cliente");
            cliente.setPassword(passwordEncoder.encode("cliente123"));
            cliente.setNombre("Cliente");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("CLIENTE").get());
            cliente.setRoles(roles);

            usuarioRepository.save(cliente);
        }

        // Crear tipos de vehículo por defecto
        if (tipoVehiculoRepository.count() == 0) {
            // Vehículo estándar
            TipoVehiculo estandar = new TipoVehiculo();
            estandar.setNombre("Estándar");
            estandar.setDescripcion("Vehículo de turismo convencional de hasta 5 pasajeros");
            tipoVehiculoRepository.save(estandar);

            // Vehículo eléctrico
            TipoVehiculo electrico = new TipoVehiculo();
            electrico.setNombre("Eléctrico");
            electrico.setDescripcion("Vehículo propulsado por energía eléctrica con estación de carga");
            tipoVehiculoRepository.save(electrico);

            // Vehículo híbrido
            TipoVehiculo hibrido = new TipoVehiculo();
            hibrido.setNombre("Híbrido");
            hibrido.setDescripcion("Vehículo que combina motor de combustión con motor eléctrico");
            tipoVehiculoRepository.save(hibrido);

            // Vehículo de lujo
            TipoVehiculo lujo = new TipoVehiculo();
            lujo.setNombre("Lujo");
            lujo.setDescripcion("Vehículo premium con características y comodidades superiores");
            tipoVehiculoRepository.save(lujo);
        }
    }

    private void createRoleIfNotFound(String roleName) {
        if (rolRepository.findByNombre(roleName).isEmpty()) {
            Rol rol = new Rol();
            rol.setNombre(roleName);
            rolRepository.save(rol);
        }
    }
}

