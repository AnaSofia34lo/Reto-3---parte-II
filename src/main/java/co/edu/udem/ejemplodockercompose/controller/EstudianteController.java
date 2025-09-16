package co.edu.udem.ejemplodockercompose.controller;

import co.edu.udem.ejemplodockercompose.model.Estudiante;
import co.edu.udem.ejemplodockercompose.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/saludo")
    public String holaMundo(){
        return "Hola Mundo";
    }

    @GetMapping("/estudiantes")
    public List<Estudiante> getEstudiantes(){
        return estudianteService.findAll();
    }

    @PostMapping("/estudiantes")
    public Estudiante createEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.create(estudiante);
    }

    @DeleteMapping("/estudiantes/{id}")
    public ResponseEntity<?> deleteEstudiante(@PathVariable Long id) {
        boolean deleted = estudianteService.deleteEstudiante(id);
        if (deleted) {
            return ResponseEntity.ok().body("Estudiante con ID " + id + " eliminado exitosamente");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/estudiantes/{id}")
    public ResponseEntity<Estudiante> getEstudianteById(@PathVariable Long id) {
        Optional<Estudiante> estudiante = estudianteService.findById(id);
        return estudiante.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
