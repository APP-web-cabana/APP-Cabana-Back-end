package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscripciones")
public class RegistrationsController {
    @Operation(summary = "Obtener todas las inscripciones")
    @GetMapping
    public ResponseEntity<?> obtenerTodas() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener una inscripción por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear una nueva inscripción")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object inscripcion) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar una inscripción existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object inscripcion) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar una inscripción por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todas las inscripciones de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener todas las inscripciones de un curso")
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<?> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok().build();
    }
}
