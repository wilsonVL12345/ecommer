package ecommer.backend.model;

import jakarta.persistence.*;

import lombok.Data;

@Entity
@Table(name = "clientes")
@Data // Usando Lombok para getters, setters y constructores

public class ClienteModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String apellido;
    private Integer celular;
    private String tipoDeCliente;
    private Integer ci;
}
