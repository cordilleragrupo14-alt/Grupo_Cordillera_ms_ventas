package cl.grupocordillera.msventas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Objeto de transferencia de datos para Ventas.
 * NUNCA se expone la entidad JPA directamente al frontend.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VentaDTO {

    private Long id;

    @NotBlank(message = "El RUT del cliente es obligatorio")
    private String rutCliente;

    @NotBlank(message = "El producto es obligatorio")
    private String producto;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;

    @NotNull(message = "El monto total es obligatorio")
    @Positive(message = "El monto debe ser mayor a 0")
    private Double montoTotal;

    private LocalDateTime fechaVenta;

    /**
     * Constructor de conveniencia usado en pruebas unitarias,
     * donde solo interesa validar el enmascaramiento del RUT.
     */
    public VentaDTO(String rutCliente) {
        this.rutCliente = rutCliente;
    }
}
