
package ec.edu.utm.rescate.controller;

import ec.edu.utm.rescate.model.Rescate;
import ec.edu.utm.rescate.repository.RescateRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rescates")
public class RescateController {

    private final RescateRepository rescateRepository;

    public RescateController(RescateRepository rescateRepository) {
        this.rescateRepository = rescateRepository;
    }

    @GetMapping
    public List<Rescate> listarRescates() {
        return rescateRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rescate> obtenerRescate(@PathVariable String id) {
        return rescateRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Rescate> crearRescate(@RequestBody Rescate rescate) {
        if (rescate.getEstado() == null || rescate.getEstado().isBlank()) {
            rescate.setEstado("Rescatado");
        }

        Rescate nuevoRescate = rescateRepository.save(rescate);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoRescate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rescate> actualizarRescate(
            @PathVariable String id,
            @RequestBody Rescate datosActualizados) {

        return rescateRepository.findById(id)
                .map(rescate -> {
                    rescate.setTitulo(datosActualizados.getTitulo());
                    rescate.setDescripcion(datosActualizados.getDescripcion());
                    rescate.setCategoria(datosActualizados.getCategoria());
                    rescate.setUrgencia(datosActualizados.getUrgencia());
                    rescate.setEstado(datosActualizados.getEstado());

                    Rescate actualizado = rescateRepository.save(rescate);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRescate(@PathVariable String id) {
        if (!rescateRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        rescateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
