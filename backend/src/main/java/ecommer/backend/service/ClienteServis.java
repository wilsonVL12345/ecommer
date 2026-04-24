package ecommer.backend.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ecommer.backend.model.ClienteModel;
import ecommer.backend.repositories.ClienteRepo;

@Service
public class ClienteServis {
    @Autowired
    private ClienteRepo clienteRepository;

    public ArrayList<ClienteModel> getClientes() {
        return (ArrayList<ClienteModel>) clienteRepository.findAll();
    }

    public ClienteModel saveCliente(ClienteModel cliente) {
        return clienteRepository.save(cliente);
    }

    public Optional<ClienteModel> getById(Long id) {
        return clienteRepository.findById(id);
    }

    public ClienteModel updateById(ClienteModel request, Long id) {
        return clienteRepository.findById(id).map(cliente -> {
            cliente.setNombre(request.getNombre());
            cliente.setApellido(request.getApellido());
            cliente.setCelular(request.getCelular());
            cliente.setTipoDeCliente(request.getTipoDeCliente());
            cliente.setCi(request.getCi());
            return clienteRepository.save(cliente);
        }).orElse(null);
    }

    public boolean deleteCliente(Long id) {
        try {
            clienteRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
