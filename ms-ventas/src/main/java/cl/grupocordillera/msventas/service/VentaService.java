package cl.grupocordillera.msventas.service;

import cl.grupocordillera.msventas.dto.VentaDTO;
import cl.grupocordillera.msventas.entity.Venta;
import cl.grupocordillera.msventas.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository repository;

    /**
     * Registra una venta:
     * 1) Guarda la venta en la BD con el RUT real (necesario para trazabilidad interna).
     * 2) Devuelve al llamador un DTO con el RUT enmascarado, cumpliendo la Ley 19.628
     *    sobre protección de datos de carácter personal.
     */
    public VentaDTO procesarVenta(VentaDTO dto) {
        Venta entidad = Venta.builder()
                .rutCliente(dto.getRutCliente())
                .producto(dto.getProducto())
                .cantidad(dto.getCantidad())
                .montoTotal(dto.getMontoTotal())
                .fechaVenta(LocalDateTime.now())
                .build();

        Venta guardada = repository.save(entidad);

        return toDTOConRutEnmascarado(guardada);
    }

    public List<VentaDTO> listarVentas() {
        return repository.findAll().stream()
                .map(this::toDTOConRutEnmascarado)
                .toList();
    }

    /**
     * Enmascara el RUT dejando visibles solo los últimos 4 caracteres.
     * Ej: "12345678-9" -> "******78-9"
     */
    public static String enmascararRut(String rut) {
        if (rut == null || rut.length() <= 4) {
            return rut;
        }
        return rut.replaceAll(".(?=.{4})", "*");
    }

    private VentaDTO toDTOConRutEnmascarado(Venta venta) {
        VentaDTO dto = new VentaDTO();
        dto.setId(venta.getId());
        dto.setRutCliente(enmascararRut(venta.getRutCliente()));
        dto.setProducto(venta.getProducto());
        dto.setCantidad(venta.getCantidad());
        dto.setMontoTotal(venta.getMontoTotal());
        dto.setFechaVenta(venta.getFechaVenta());
        return dto;
    }
}
