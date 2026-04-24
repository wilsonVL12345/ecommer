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

import ecommer.backend.model.VentaModel;
import ecommer.backend.service.VentaServis;

@RestController
@RequestMapping("/ventas")
public class VentaController {
    @Autowired
    private VentaServis ventaService;

    @GetMapping
    public ArrayList<VentaModel> mostrarVentas() {
        return this.ventaService.getVentas();
    }

    @PostMapping("/new")
    public ResponseEntity<VentaModel> guardarVenta(@RequestBody VentaModel venta) {
        return new ResponseEntity<>(this.ventaService.saveVenta(venta), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Optional<VentaModel> getVentaById(@PathVariable Long id) {
        return this.ventaService.getById(id);
    }

    @PutMapping("/{id}")
    public VentaModel updateVentaById(@RequestBody VentaModel request, @PathVariable Long id) {
        return this.ventaService.updateById(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        boolean ok = this.ventaService.deleteVenta(id);
        if (ok) {
            return ResponseEntity.ok("Venta eliminada correctamente ID: " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo eliminar la venta ID: " + id);
        }
    }
}
