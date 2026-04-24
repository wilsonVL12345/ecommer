package ecommer.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "productos")
@Data
public class ProductoModel {

@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String modelo;
    private String descripcion;
    private Integer cantidad;
    private Double precio;
    private String categoria;
    private String unidadDeMedida;
    private String imagen; // Se recomienda guardar la URL o el path
    private Boolean estado;
}