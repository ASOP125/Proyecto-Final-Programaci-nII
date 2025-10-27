package umg.edu.logisticayenvios.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umg.edu.logisticayenvios.entity.Entrega;
import umg.edu.logisticayenvios.repository.EntregaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EntregaService {

    private final EntregaRepository entregaRepository;

    @Autowired
    public EntregaService(EntregaRepository entregaRepository) {
        this.entregaRepository = entregaRepository;
    }

    // Listar todas las entregas
    public List<Entrega> listarEntregas() {
        return entregaRepository.findAll();
    }

    // Obtener entrega por ID
    public Optional<Entrega> obtenerEntregaPorId(Long id) {
        return entregaRepository.findById(id);
    }

    // Crear una nueva entrega
    public Entrega crearEntrega(Entrega entrega) {
        return entregaRepository.save(entrega);
    }

    // Actualizar una entrega existente
    public Optional<Entrega> actualizarEntrega(Long id, Entrega entregaActualizada) {
        return entregaRepository.findById(id).map(entrega -> {
            entrega.setEstado(entregaActualizada.getEstado());
            entrega.setFechaEntrega(entregaActualizada.getFechaEntrega());
            entrega.setTransportista(entregaActualizada.getTransportista());
            entrega.setOrdenEnvio(entregaActualizada.getOrdenEnvio());
            return entregaRepository.save(entrega);
        });
    }

    // Eliminar entrega
    public boolean eliminarEntrega(Long id) {
        if (entregaRepository.existsById(id)) {
            entregaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
