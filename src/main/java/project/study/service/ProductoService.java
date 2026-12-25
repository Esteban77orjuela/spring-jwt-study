package project.study.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.study.entity.Producto;
import project.study.repository.ProductoRepository;

import java.util.List;
import java.util.Optional;

@Service @RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public Optional<Producto> findById(Long id){ return productoRepository.findById(id);}

    public List<Producto> findAll(){ return  productoRepository.findAll();}

    public Producto saveProduct(Producto producto){return productoRepository.save(producto);}

    public Producto updateProduct(Long id, Producto producto) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));

        productoExistente.setNombre(producto.getNombre());
        productoExistente.setPrecio(producto.getPrecio());
        productoExistente.setStock(producto.getStock());

        return productoRepository.save(productoExistente);
    }

    public void deleteProduct(Long id){
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no existente"));

        productoRepository.deleteById(id);
    }

}
