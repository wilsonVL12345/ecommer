package ecommer.backend.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ecommer.backend.model.VentaModel;
import ecommer.backend.repositories.VentaRepo;

@Service
public class VentaServis {
    @Autowired
    private VentaRepo ventaRepository;

    public ArrayList<VentaModel> getVentas() {
        return (ArrayList<VentaModel>) ventaRepository.findAll();
    }

    public VentaModel saveVenta(VentaModel venta) {
        // La fecha se asigna automáticamente en el modelo, pero podemos asegurarnos aquí
        if (venta.getFechaVenta() == null) {
            venta.setFechaVenta(java.time.LocalDateTime.now());
        }
        return ventaRepository.save(venta);
    }

    public Optional<VentaModel> getById(Long id) {
        return ventaRepository.findById(id);
    }

    public VentaModel updateById(VentaModel request, Long id) {
        return ventaRepository.findById(id).map(venta -> {
            venta.setProducto(request.getProducto());
            venta.setCliente(request.getCliente());
            venta.setUsuario(request.getUsuario());
            venta.setCantidad(request.getCantidad());
            venta.setPrecioUnitario(request.getPrecioUnitario());
            venta.setDescuento(request.getDescuento());
            venta.setTotal(request.getTotal());
            // Normalmente la fecha de venta original no se debería editar, 
            // pero si lo necesitas, puedes añadirlo aquí.
            return ventaRepository.save(venta);
        }).orElse(null);
    }

    public boolean deleteVenta(Long id) {
        try {
            ventaRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
