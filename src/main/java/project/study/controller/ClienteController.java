package project.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.study.entity.Cliente;
import project.study.service.ClienteService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @GetMapping()
    public List<Cliente> buscarClientes() {
        return clienteService.buscarClientes();
    }

    @PostMapping()
    public Cliente guardarCliente(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    @PutMapping("/{id}")
    public Cliente actualizarClientePorId(@PathVariable Long id, @RequestBody Cliente cliente) {
        return clienteService.actualizarCliente(id, cliente);
    }

    @DeleteMapping("/{id}")
    public void eliminarClientePorId(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
    }
}
