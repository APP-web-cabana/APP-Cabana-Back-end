package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gamificacion")
public class GamificationsController {

    @Operation(summary = "Obtener todas las insignias")
    @GetMapping
    public ResponseEntity<?> obtenerTodasInsignias() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener una insignia por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerInsigniaPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear una nueva insignia")
    @PostMapping
    public ResponseEntity<?> crearInsignia(@RequestBody Object insignia) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar una insignia existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarInsignia(@PathVariable Long id, @RequestBody Object insignia) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar una insignia por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarInsignia(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todas las insignias de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> obtenerInsigniasDeUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Asignar una insignia a un usuario")
    @PostMapping("/{id}/asignar")
    public ResponseEntity<?> asignarInsignia(@PathVariable Long id, @RequestParam Long usuarioId) {
        // puedes cambiar a @RequestBody si prefieres enviar más datos
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Revocar una insignia a un usuario")
    @DeleteMapping("/{id}/revocar/{usuarioId}")
    public ResponseEntity<?> revocarInsignia(@PathVariable Long id, @PathVariable Long usuarioId) {
        return ResponseEntity.ok().build();
    }
}
