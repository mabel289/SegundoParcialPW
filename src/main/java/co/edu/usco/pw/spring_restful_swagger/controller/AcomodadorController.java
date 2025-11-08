package co.edu.usco.pw.spring_restful_swagger.controller;

import co.edu.usco.pw.spring_restful_swagger.model.RegistroVehiculo;
import co.edu.usco.pw.spring_restful_swagger.service.RegistroVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/acomodador")
@Tag(name = "Acomodador", description = "APIs para la gestión de vehículos en el parqueadero")
public class AcomodadorController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @GetMapping
    @Operation(summary = "Ver panel del acomodador", 
               description = "Muestra el panel principal del acomodador con los vehículos actualmente en el parqueadero")
    @ApiResponse(responseCode = "200", description = "Panel mostrado correctamente")
    public String panelAcomodador(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarVehiculosEnParqueadero());
        return "acomodador/panel";
    }

    @GetMapping("/actualizar-ubicacion/{id}")
    @Operation(summary = "Mostrar formulario de actualización de ubicación", 
               description = "Muestra el formulario para actualizar la ubicación de un vehículo")
    @ApiResponse(responseCode = "200", description = "Formulario mostrado correctamente")
    @ApiResponse(responseCode = "404", description = "Vehículo no encontrado")
    public String actualizarUbicacionForm(
            @Parameter(description = "ID del vehículo a actualizar", required = true)
            @PathVariable Long id, 
            Model model) {
        Optional<RegistroVehiculo> registro = registroVehiculoService.buscarPorId(id);
        if (registro.isPresent()) {
            model.addAttribute("registro", registro.get());
            // Verificar si hay mensajes de error para mostrar
            if (!model.containsAttribute("error") && !model.containsAttribute("success")) {
                // Si no hay mensajes en el modelo, verificar en los flash attributes
                model.asMap().computeIfAbsent("error", k -> null);
                model.asMap().computeIfAbsent("success", k -> null);
            }
            return "acomodador/actualizar-ubicacion";
        }
        return "redirect:/acomodador";
    }

    @PostMapping("/actualizar-ubicacion")
    @Operation(summary = "Actualizar ubicación de vehículo", 
               description = "Actualiza la ubicación de un vehículo en el parqueadero")
    @ApiResponse(responseCode = "302", description = "Ubicación actualizada correctamente")
    @ApiResponse(responseCode = "400", description = "Error en los datos proporcionados")
    public String actualizarUbicacion(
            @Parameter(description = "ID del vehículo", required = true)
            @RequestParam Long id,
            @Parameter(description = "Nueva ubicación del vehículo", required = true)
            @RequestParam String ubicacion,
            RedirectAttributes redirectAttributes) {
        try {
            registroVehiculoService.actualizarUbicacion(id, ubicacion);
            redirectAttributes.addFlashAttribute("success", "Ubicación actualizada exitosamente");
            return "redirect:/acomodador";
        } catch (ConstraintViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getConstraintViolations().iterator().next().getMessage());
            return "redirect:/acomodador/actualizar-ubicacion/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar la ubicación: " + e.getMessage());
            return "redirect:/acomodador/actualizar-ubicacion/" + id;
        }
    }
}
