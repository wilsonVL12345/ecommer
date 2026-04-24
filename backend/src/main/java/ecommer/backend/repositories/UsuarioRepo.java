package ecommer.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ecommer.backend.model.UsuarioModel;

@Repository
public interface UsuarioRepo extends JpaRepository <UsuarioModel, Long>{

}
