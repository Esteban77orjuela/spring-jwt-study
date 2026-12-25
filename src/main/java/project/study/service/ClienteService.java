package project.study.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.study.entity.Cliente;
import project.study.repository.ClienteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public List<Cliente> buscarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente actualizarCliente(Long id, Cliente cliente) {
        Cliente clienteExiste = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el id " + id));

        clienteExiste.setName(cliente.getName());
        clienteExiste.setLastName(cliente.getLastName());

        return clienteRepository.save(clienteExiste);
    }

    public void eliminarCliente(Long id) {
        Cliente clienteExiste = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el id " + id));

        clienteRepository.deleteById(id);
    }
}
