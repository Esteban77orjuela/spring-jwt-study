package project.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.study.entity.Orden;
import project.study.service.OrdenService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/ordenes")
public class OrdenController {

    private final OrdenService ordenService;

    @GetMapping("/{id}")
    public Orden buscarPorId(@PathVariable Long id){
        return ordenService.buscarPorId(id);
    }

    @GetMapping()
    public List<Orden> listarTodasLasOrdenes(){
        return ordenService.buscarOrdenes();
    }

    @PostMapping()
    public Orden guardarOrden(@RequestBody Orden orden){
        return ordenService.guardarOrden(orden);
    }

    @PutMapping("/{id}")
    public Orden actualizarOrden(@PathVariable Long id, @RequestBody Orden orden){
        return ordenService.actualizarOrden(id, orden);
    }

    @DeleteMapping("/{id}")
    public void eliminarOrden(@PathVariable Long id){
        ordenService.eliminarOrden(id);
    }




}
