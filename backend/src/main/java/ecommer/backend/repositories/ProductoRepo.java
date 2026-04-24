package ecommer.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ecommer.backend.model.ProductoModel;

@Repository
public interface ProductoRepo extends JpaRepository <ProductoModel, Long> {

}
