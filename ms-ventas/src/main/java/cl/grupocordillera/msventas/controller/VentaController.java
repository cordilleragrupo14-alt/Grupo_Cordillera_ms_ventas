package cl.grupocordillera.msventas.controller;

import cl.grupocordillera.msventas.dto.VentaDTO;
import cl.grupocordillera.msventas.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @PostMapping
    public ResponseEntity<VentaDTO> registrar(@Valid @RequestBody VentaDTO dto) {
        return ResponseEntity.ok(ventaService.procesarVenta(dto));
    }

    @GetMapping
    public ResponseEntity<List<VentaDTO>> listar() {
        return ResponseEntity.ok(ventaService.listarVentas());
    }
}
