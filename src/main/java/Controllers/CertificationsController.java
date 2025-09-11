package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/certificados")
public class CertificationsController {

    @Operation(summary = "Obtener todos los certificados")
    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener un certificado por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear un nuevo certificado")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object certificado) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar un certificado existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object certificado) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar un certificado por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todos los certificados de un usuario")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok().build();
    }
}
