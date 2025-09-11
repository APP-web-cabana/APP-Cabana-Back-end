package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluationsController {
    @Operation(summary = "Obtener todas las evaluaciones")
    @GetMapping
    public ResponseEntity<?> obtenerTodas() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener una evaluación por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear una nueva evaluación")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object evaluacion) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar una evaluación existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object evaluacion) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar una evaluación por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todas las evaluaciones de un curso")
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<?> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok().build();
    }
}
