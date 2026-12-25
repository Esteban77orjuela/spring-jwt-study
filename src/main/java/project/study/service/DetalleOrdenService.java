package project.study.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.study.entity.DetalleOrden;
import project.study.repository.DetalleOrdenRepository;

import java.util.List;

@Service @RequiredArgsConstructor
public class DetalleOrdenService {

    private final DetalleOrdenRepository detalleOrdenRepository;


    public DetalleOrden buscarPorId(Long id){

        return detalleOrdenRepository.findById(id).orElse(null);

    }

    public List<DetalleOrden> listarDetallenOrden(){
        return detalleOrdenRepository.findAll();
    }


    public DetalleOrden guardarDetalleOrden(DetalleOrden detalleOrden){

        return detalleOrdenRepository.save(detalleOrden);
    }

    public DetalleOrden actualizarDetalleOrden(DetalleOrden detalleOrden, Long id){

        DetalleOrden detalleOrdenExistente = detalleOrdenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle orden no encontrada con este id " + id));


        detalleOrdenExistente.setCantidad(detalleOrden.getCantidad());
        detalleOrdenExistente.setPrecioUnitario(detalleOrden.getPrecioUnitario());

        return detalleOrdenRepository.save(detalleOrdenExistente);
    }

    public void eliminarDetalleOrden(Long id){

        DetalleOrden detalleOrdenExiste = detalleOrdenRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No existe el detalle orden con este id " + id));

        detalleOrdenRepository.deleteById(id);
    }






}
