package project.study.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.study.entity.Orden;
import project.study.repository.OrdenRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class OrdenService {

    private final OrdenRepository ordenRepository;

    public Orden buscarPorId(Long id){
        return ordenRepository.findById(id).orElse(null);
    }

    public List<Orden> buscarOrdenes(){
        return ordenRepository.findAll();
    }

    public Orden guardarOrden(Orden orden){

        return ordenRepository.save(orden);
    }

    public Orden actualizarOrden(Long id, Orden orden){

        Orden ordenBuscada = ordenRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Orden no encontrada con el ID; " + id));

        ordenBuscada.setEstado(orden.getEstado());
        ordenBuscada.setFecha(orden.getFecha());

        return ordenRepository.save(ordenBuscada);

    }

    public void eliminarOrden(Long id){

        Orden ordenBuscada = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada por el ID " + id ));

        ordenRepository.deleteById(id);
    }
}
