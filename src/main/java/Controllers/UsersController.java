package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsersController {

    @Operation(summary = "Obtener todos los usuarios")
    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener un usuario por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear un nuevo usuario")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object usuario) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar un usuario existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object usuario) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar un usuario por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener todos los cursos inscritos de un usuario")
    @GetMapping("/{id}/cursos")
    public ResponseEntity<?> obtenerCursosDeUsuario(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}
