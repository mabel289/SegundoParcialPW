package co.edu.usco.pw.spring_restful_swagger.controller;

import co.edu.usco.pw.spring_restful_swagger.service.RegistroVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cliente")
@Tag(name = "Cliente", description = "APIs para la gestión de clientes del parqueadero")
public class ClienteController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @GetMapping
    @Operation(summary = "Ver panel del cliente", 
               description = "Muestra el panel principal del cliente con los vehículos registrados")
    @ApiResponse(responseCode = "200", description = "Panel mostrado correctamente")
    public String panelCliente(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "cliente/panel";
    }

    @GetMapping("/buscar")
    @Operation(summary = "Mostrar formulario de búsqueda", 
               description = "Muestra el formulario para buscar vehículos por placa")
    @ApiResponse(responseCode = "200", description = "Formulario mostrado correctamente")
    public String buscarVehiculo() {
        return "cliente/buscar";
    }

    @PostMapping("/buscar")
    @Operation(summary = "Buscar vehículo por placa", 
               description = "Busca un vehículo por su número de placa")
    @ApiResponse(responseCode = "200", description = "Búsqueda completada")
    public String buscarVehiculoPorPlaca(
            @RequestParam String placa, 
            Model model) {
        model.addAttribute("registros", registroVehiculoService.buscarPorPlaca(placa));
        return "cliente/resultados";
    }
}

