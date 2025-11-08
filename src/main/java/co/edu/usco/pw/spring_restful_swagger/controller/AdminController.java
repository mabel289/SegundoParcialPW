package co.edu.usco.pw.spring_restful_swagger.controller;

import co.edu.usco.pw.spring_restful_swagger.model.RegistroVehiculo;
import co.edu.usco.pw.spring_restful_swagger.model.TipoVehiculo;
import co.edu.usco.pw.spring_restful_swagger.model.Usuario;
import co.edu.usco.pw.spring_restful_swagger.service.RegistroVehiculoService;
import co.edu.usco.pw.spring_restful_swagger.service.TipoVehiculoService;
import co.edu.usco.pw.spring_restful_swagger.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
@Tag(name = "Administración", description = "APIs para la gestión administrativa del sistema de parqueadero")
public class AdminController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String panelAdmin(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "admin/panel";
    }

    @Operation(
            summary = "Listar todos los registros",
            description = "Obtiene una lista de todos los registros de vehículos en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de registros obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/registros")
    public String listarRegistros(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "admin/registros";
    }

    @Operation(
            summary = "Mostrar formulario de nuevo registro",
            description = "Muestra el formulario para crear un nuevo registro de vehículo"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formulario mostrado correctamente"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/registros/nuevo")
    public String nuevoRegistroForm(Model model) {
        model.addAttribute("registro", new RegistroVehiculo());
        model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
        return "admin/registro-form";
    }

    @Operation(
            summary = "Guardar un registro de vehículo",
            description = "Crea o actualiza un registro de vehículo en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "302", description = "Registro guardado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos del formulario inválidos"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PostMapping("/registros/guardar")
    public String guardarRegistro(
            @Parameter(description = "Datos del registro del vehículo")
            @Valid @ModelAttribute("registro") RegistroVehiculo registro,
            BindingResult result,
            Authentication authentication,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
            return "admin/registro-form";
        }

        // Si es un registro existente, obtener los datos actuales para preservar los valores no modificados
        if (registro.getId() != null) {
            Optional<RegistroVehiculo> registroExistente = registroVehiculoService.buscarPorId(registro.getId());
            if (registroExistente.isPresent()) {
                // Mantener todos los datos originales excepto la hora de salida
                RegistroVehiculo existente = registroExistente.get();
                LocalTime nuevaHoraSalida = registro.getHoraSalida();

                // Copiar todos los campos del registro existente
                registro = new RegistroVehiculo();
                registro.setId(existente.getId());
                registro.setPlaca(existente.getPlaca());
                registro.setHoraEntrada(existente.getHoraEntrada());
                registro.setUbicacion(existente.getUbicacion());
                registro.setTipoVehiculo(existente.getTipoVehiculo());
                registro.setRegistradoPor(existente.getRegistradoPor());

                // Solo actualizar la hora de salida si se proporcionó una nueva
                registro.setHoraSalida(nuevaHoraSalida != null ? nuevaHoraSalida : existente.getHoraSalida());
            }
        }

        // Obtener el usuario actual
        String username = authentication.getName();
        Optional<Usuario> usuario = usuarioService.buscarPorUsername(username);

        if (usuario.isPresent()) {
            registro.setRegistradoPor(usuario.get());
            registroVehiculoService.guardar(registro);
            return "redirect:/admin/registros";
        } else {
            return "error";
        }
    }

    @GetMapping("/registros/editar/{id}")
    public String editarRegistroForm(@PathVariable Long id, Model model) {
        Optional<RegistroVehiculo> registro = registroVehiculoService.buscarPorId(id);
        if (registro.isPresent()) {
            model.addAttribute("registro", registro.get());
            model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
            return "admin/registro-form";
        }
        return "redirect:/admin/registros";
    }

    @GetMapping("/registros/eliminar/{id}")
    public String eliminarRegistro(@PathVariable Long id) {
        registroVehiculoService.eliminar(id);
        return "redirect:/admin/registros";
    }

    @GetMapping("/tipos-vehiculo")
    public String listarTiposVehiculo(Model model) {
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        return "admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/nuevo")
    public String nuevoTipoVehiculoForm(Model model) {
        model.addAttribute("tipo", new TipoVehiculo());
        return "admin/tipo-vehiculo-form";
    }

    @PostMapping("/tipos-vehiculo/guardar")
    public String guardarTipoVehiculo(@Valid @ModelAttribute("tipo") TipoVehiculo tipo,
                                      BindingResult result) {
        if (result.hasErrors()) {
            return "admin/tipo-vehiculo-form";
        }

        tipoVehiculoService.guardar(tipo);
        return "redirect:/admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/editar/{id}")
    public String editarTipoVehiculoForm(@PathVariable Long id, Model model) {
        Optional<TipoVehiculo> tipo = tipoVehiculoService.buscarPorId(id);
        if (tipo.isPresent()) {
            model.addAttribute("tipo", tipo.get());
            return "admin/tipo-vehiculo-form";
        }
        return "redirect:/admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/eliminar/{id}")
    public String eliminarTipoVehiculo(@PathVariable Long id) {
        tipoVehiculoService.eliminar(id);
        return "redirect:/admin/tipos-vehiculo";
    }
}
