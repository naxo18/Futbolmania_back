
package cl.duoc.futbolmania.controller;

import cl.duoc.futbolmania.model.Boleta;
import cl.duoc.futbolmania.service.BoletaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
@CrossOrigin(origins = "http://localhost:5173")
public class BoletaController {

    private final BoletaService service;

    public BoletaController(BoletaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Boleta> listar() {
        return service.listar();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Boleta> listarPorUsuario(@PathVariable Long usuarioId) {
        return service.listarPorUsuario(usuarioId);
    }
}

