package umg.edu.logisticayenvios.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import umg.edu.logisticayenvios.entity.Entrega;
import umg.edu.logisticayenvios.service.EntregaService;

import java.util.List;

@RestController
@RequestMapping("/entregas")
@CrossOrigin(origins = "*")
public class EntregaController {

    private final EntregaService entregaService;

    public EntregaController(EntregaService entregaService) {
        this.entregaService = entregaService;
    }

    // Listar todas las entregas
    @GetMapping
    public List<Entrega> listarEntregas() {
        return entregaService.listarEntregas();
    }

    // Obtener entrega por ID
    @GetMapping("/{id}")
    public ResponseEntity<Entrega> obtenerEntrega(@PathVariable Long id) {
        return entregaService.obtenerEntregaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nueva entrega
    @PostMapping
    public Entrega crearEntrega(@RequestBody Entrega entrega) {
        return entregaService.crearEntrega(entrega);
    }

    // Actualizar entrega
    @PutMapping("/{id}")
    public ResponseEntity<Entrega> actualizarEntrega(@PathVariable Long id, @RequestBody Entrega entregaActualizada) {
        return entregaService.actualizarEntrega(id, entregaActualizada)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar entrega
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEntrega(@PathVariable Long id) {
        boolean eliminado = entregaService.eliminarEntrega(id);
        return eliminado ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
