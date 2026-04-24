package ecommer.backend.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ecommer.backend.model.ProductoModel;
import ecommer.backend.repositories.ProductoRepo;
@Service
public class ProductoServis {
    @Autowired
    private ProductoRepo productoRepository;

    public ArrayList<ProductoModel> getProductos() {
        return (ArrayList<ProductoModel>) productoRepository.findAll();
    }

    public ProductoModel saveProducto(ProductoModel producto) {
        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }
        return productoRepository.save(producto);
    }

    public Optional<ProductoModel> getById(Long id) {
        return productoRepository.findById(id);
    }

    public ProductoModel updateById(ProductoModel request, Long id) {
        return productoRepository.findById(id).map(producto -> {
            producto.setNombre(request.getNombre());
            producto.setModelo(request.getModelo());
            producto.setDescripcion(request.getDescripcion());
            producto.setCantidad(request.getCantidad());
            producto.setPrecio(request.getPrecio());
            producto.setCategoria(request.getCategoria());
            producto.setUnidadDeMedida(request.getUnidadDeMedida());
            producto.setImagen(request.getImagen());
            producto.setEstado(request.getEstado());
            return productoRepository.save(producto);
        }).orElse(null);
    }

    public boolean deleteProducto(Long id) {
        try {
            productoRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
