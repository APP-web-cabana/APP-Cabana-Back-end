package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/modulos")
public class ModulesController {
    @Operation(summary = "Obtener todos los módulos")
    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener un módulo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear un nuevo módulo")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object modulo) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar un módulo existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object modulo) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar un módulo por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todas las lecciones de un módulo")
    @GetMapping("/{id}/lecciones")
    public ResponseEntity<?> obtenerLecciones(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}
