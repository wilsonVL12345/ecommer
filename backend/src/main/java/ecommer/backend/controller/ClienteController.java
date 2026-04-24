package ecommer.backend.controller;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ecommer.backend.model.ClienteModel;
import ecommer.backend.service.ClienteServis;
@RestController
@RequestMapping("/clientes")

public class ClienteController {
    @Autowired
    private ClienteServis clienteService;

    @GetMapping
    public ArrayList<ClienteModel> mostrarClientes() {
        return this.clienteService.getClientes();
    }

    @PostMapping("/new")
    public ResponseEntity<ClienteModel> guardarCliente(@RequestBody ClienteModel cliente) {
        return new ResponseEntity<>(this.clienteService.saveCliente(cliente), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Optional<ClienteModel> getClienteById(@PathVariable Long id) {
        return this.clienteService.getById(id);
    }

    @PutMapping("/{id}")
    public ClienteModel updateClienteById(@RequestBody ClienteModel request, @PathVariable Long id) {
        return this.clienteService.updateById(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        boolean ok = this.clienteService.deleteCliente(id);
        if (ok) {
            return ResponseEntity.ok("Cliente eliminado correctamente ID: " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo eliminar el cliente ID: " + id);
        }
    }
}
