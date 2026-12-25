package project.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.study.entity.Producto;
import project.study.service.ProductoService;

import java.util.List;

@RestController @RequiredArgsConstructor
@RequestMapping("api/productos")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping("/{id}")
    public Producto buscarPorId(@PathVariable Long id){
        return productoService.findById(id).orElse(null);
    }

    @GetMapping()
    public List<Producto> encontrarTodos(){
        return productoService.findAll();
    }

    @PostMapping()
    public Producto guardarProducto(@RequestBody Producto producto){
        return productoService.saveProduct(producto);
    }

    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto producto){
        return productoService.updateProduct(id, producto);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id){
        productoService.deleteProduct(id);
    }


}
