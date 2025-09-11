package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/respuestas")
public class AnswersController {
    @Operation(summary = "Obtener todas las respuestas")
    @GetMapping
    public ResponseEntity<?> obtenerTodas() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener una respuesta por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Registrar (crear) una respuesta a una evaluación")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object respuesta) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar una respuesta existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object respuesta) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar una respuesta por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todas las respuestas de una evaluación")
    @GetMapping("/evaluacion/{evaluacionId}")
    public ResponseEntity<?> obtenerPorEvaluacion(@PathVariable Long evaluacionId) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener todas las respuestas de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Calificar una respuesta (asignar puntuación)")
    @PutMapping("/{id}/calificar")
    public ResponseEntity<?> calificarRespuesta(@PathVariable Long id, @RequestBody Object payload) {
        // payload puede contener { "puntuacion": 85.0, "comentario": "..." }
        return ResponseEntity.ok().build();
    }
}
