package project.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.study.entity.DetalleOrden;
import project.study.service.DetalleOrdenService;

import java.util.List;

@RequestMapping("api/detalleorden")
@RestController @RequiredArgsConstructor
public class DetalleOrdenController {

    private final DetalleOrdenService detalleOrdenService;

    @GetMapping("/{id}")
    public DetalleOrden buscarPorId(@PathVariable Long id){
        return detalleOrdenService.buscarPorId(id);
    }

    @GetMapping()
    public List<DetalleOrden> buscarTodasDetallesOrdenes(){

        return detalleOrdenService.listarDetallenOrden();
    }

    @PostMapping()
    public DetalleOrden guardarDetalleOrden(@RequestBody DetalleOrden detalleOrden){
        return detalleOrdenService.guardarDetalleOrden(detalleOrden);

    }

    @PutMapping("/{id}")
    public DetalleOrden actualizarDetalleOrden(@PathVariable Long id, @RequestBody DetalleOrden detalleOrden){

        return detalleOrdenService.actualizarDetalleOrden(detalleOrden,id);
    }

    @DeleteMapping("/{id}")
    public void eliminarDetalleOrdenPorid(@PathVariable Long id){

        detalleOrdenService.eliminarDetalleOrden(id);

    }




}
