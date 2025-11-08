package co.edu.usco.pw.spring_restful_swagger.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@Tag(name = "Login", description = "APIs para la autenticación")
public class LoginController {

    @GetMapping("/login")
    @Operation(summary = "Mostrar formulario de login", description = "Muestra el formulario de login")
    @ApiResponse(responseCode = "200", description = "Formulario de login mostrado correctamente")
    public String login() {
        return "login";
    }
    
    @PostMapping("/login")
    @Operation(summary = "Procesar inicio de sesión", 
               description = "Procesa las credenciales de inicio de sesión")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "302", description = "Redirección a la página de dashboard si el inicio de sesión es exitoso"),
        @ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    })
    public String processLogin(
            @Parameter(description = "Nombre de usuario", required = true) 
            @RequestParam String username,
            @Parameter(description = "Contraseña", required = true) 
            @RequestParam String password) {
        // Spring Security manejará la autenticación
        return "redirect:/dashboard";
    }

    @GetMapping("/acceso-denegado")
    @Operation(summary = "Mostrar página de acceso denegado", description = "Muestra la página de acceso denegado")
    @ApiResponse(responseCode = "200", description = "Página de acceso denegado mostrada correctamente")
    public String accesoDenegado() {
        return "acceso-denegado";
    }

    @GetMapping("/dashboard")
    @Operation(summary = "Mostrar página de dashboard", description = "Muestra la página de dashboard")
    @ApiResponse(responseCode = "200", description = "Página de dashboard mostrada correctamente")
    public String dashboard() {
        return "dashboard";
    }
}
