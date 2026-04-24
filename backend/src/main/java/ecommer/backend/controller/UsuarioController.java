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

import ecommer.backend.model.UsuarioModel;
import ecommer.backend.service.UsuarioServis;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioServis usuarioService;

    @GetMapping
    public ArrayList<UsuarioModel> mostrarUsuarios() {
        return this.usuarioService.getUsuarios();
    }

    @PostMapping("/new")
    public ResponseEntity<UsuarioModel> guardarUsuario(@RequestBody UsuarioModel usuario) {
        return new ResponseEntity<>(this.usuarioService.saveUsuario(usuario), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Optional<UsuarioModel> getUsuarioById(@PathVariable Long id) {
        return this.usuarioService.getById(id);
    }

    @PutMapping("/{id}")
    public UsuarioModel updateUsuarioById(@RequestBody UsuarioModel request, @PathVariable Long id) {
        return this.usuarioService.updateById(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        boolean ok = this.usuarioService.deleteUsuario(id);
        if (ok) {
            return ResponseEntity.ok("Usuario eliminado correctamente ID: " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo eliminar el usuario ID: " + id);
        }
    }
}
