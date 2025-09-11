package Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cursos")
public class CoursesController {

    @Operation(summary = "Obtener todos los cursos")
    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener un curso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Crear un nuevo curso")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Object curso) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Actualizar un curso existente")
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Object curso) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Eliminar un curso por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @Operation(summary = "Obtener los módulos de un curso")
    @GetMapping("/{id}/modulos")
    public ResponseEntity<?> obtenerModulos(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Obtener los estudiantes inscritos en un curso")
    @GetMapping("/{id}/estudiantes")
    public ResponseEntity<?> obtenerEstudiantes(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}
