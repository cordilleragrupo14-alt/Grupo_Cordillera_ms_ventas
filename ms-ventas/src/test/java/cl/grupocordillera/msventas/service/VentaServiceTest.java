package cl.grupocordillera.msventas.service;

import cl.grupocordillera.msventas.dto.VentaDTO;
import cl.grupocordillera.msventas.entity.Venta;
import cl.grupocordillera.msventas.repository.VentaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {

    @Mock
    private VentaRepository repository;

    @InjectMocks
    private VentaService ventaService;

    @Test
    void testEnmascaramientoRut() {
        // Arrange
        VentaDTO ventaEntrada = new VentaDTO();
        ventaEntrada.setRutCliente("12345678-9");
        ventaEntrada.setProducto("Notebook");
        ventaEntrada.setCantidad(1);
        ventaEntrada.setMontoTotal(500000.0);

        Venta ventaGuardada = Venta.builder()
                .id(1L)
                .rutCliente("12345678-9") // en BD se guarda el RUT real
                .producto("Notebook")
                .cantidad(1)
                .montoTotal(500000.0)
                .fechaVenta(LocalDateTime.now())
                .build();

        when(repository.save(any(Venta.class))).thenReturn(ventaGuardada);

        // Act
        VentaDTO resultado = ventaService.procesarVenta(ventaEntrada);

        // Assert: el RUT que vuelve al cliente debe estar enmascarado
        assertNotNull(resultado);
        assertTrue(resultado.getRutCliente().contains("*"));
        assertFalse(resultado.getRutCliente().equals("12345678-9"));
        assertTrue(resultado.getRutCliente().endsWith("78-9"));
    }

    @Test
    void testEnmascararRutMetodoEstatico() {
        String resultado = VentaService.enmascararRut("12345678-9");
        assertEquals("******78-9", resultado);
    }

    @Test
    void testEnmascararRutCortoNoFalla() {
        // RUT muy corto: no debería lanzar excepción
        String resultado = VentaService.enmascararRut("1-9");
        assertEquals("1-9", resultado);
    }
}
