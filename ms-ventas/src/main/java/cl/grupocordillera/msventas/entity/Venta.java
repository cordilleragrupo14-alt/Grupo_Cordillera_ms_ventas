package cl.grupocordillera.msventas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad de persistencia. Vive únicamente entre el Service y la Base de Datos.
 * Guarda el RUT en texto plano (el enmascaramiento es solo para la respuesta al cliente).
 */
@Entity
@Table(name = "ventas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rut_cliente", nullable = false, length = 20)
    private String rutCliente;

    @Column(nullable = false)
    private String producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "monto_total", nullable = false)
    private Double montoTotal;

    @Column(name = "fecha_venta", nullable = false)
    private LocalDateTime fechaVenta;
}
