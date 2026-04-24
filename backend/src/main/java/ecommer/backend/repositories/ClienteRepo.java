package ecommer.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ecommer.backend.model.ClienteModel;
@Repository
public interface ClienteRepo extends JpaRepository <ClienteModel , Long >{

}
