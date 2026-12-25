package project.study.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter @Getter @AllArgsConstructor @NoArgsConstructor
@Table(name="detallesOrdenes")
public class DetalleOrden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive
    private Integer cantidad;
    @PositiveOrZero
    private BigDecimal precioUnitario;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="orden_id")
    private Orden orden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="producto_id")
    private Producto producto;



}
