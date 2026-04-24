package ecommer.backend.model;

import jakarta.persistence.*;

import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data // Usando Lombok para getters, setters y constructores

public class UsuarioModel {
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String apellido;
    private Integer ci;
    private String user;
    private String password; // Nota: Recuerda usar BCrypt para cifrar esto
    private String cargo;
    private Boolean estado = true;
}
