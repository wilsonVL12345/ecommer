package ecommer.backend.controller;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ecommer.backend.model.ProductoModel;
import ecommer.backend.service.ProductoServis;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoServis productoService;

    @GetMapping
    public ArrayList<ProductoModel> mostrarProductos() {
        return this.productoService.getProductos();
    }

    @PostMapping("/new")
    public ResponseEntity<ProductoModel> guardarProducto(@RequestBody ProductoModel producto) {
        return new ResponseEntity<>(this.productoService.saveProducto(producto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Optional<ProductoModel> getProductoById(@PathVariable Long id) {
        return this.productoService.getById(id);
    }

    @PutMapping("/{id}")
    public ProductoModel updateProductoById(@RequestBody ProductoModel request, @PathVariable Long id) {
        return this.productoService.updateById(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        boolean ok = this.productoService.deleteProducto(id);
        if (ok) {
            return ResponseEntity.ok("Producto eliminado correctamente ID: " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo eliminar el producto ID: " + id);
        }
    }
}
