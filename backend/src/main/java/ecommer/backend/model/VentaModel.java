package ecommer.backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "ventas")
public class VentaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con Producto (id_productos)
    @ManyToOne
    @JoinColumn(name = "id_productos", nullable = false)
    private ProductoModel producto;

    // Relación con Cliente (id_cliente)
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private ClienteModel cliente;

    // Relación con Usuario (id_user)
    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private UsuarioModel usuario;

    private Integer cantidad;
    private Double precioUnitario;
    private Double descuento;
    private Double total;
    private LocalDateTime fechaVenta = LocalDateTime.now();
}
