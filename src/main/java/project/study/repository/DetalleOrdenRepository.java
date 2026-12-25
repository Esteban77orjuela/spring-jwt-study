package project.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.study.entity.DetalleOrden;

@Repository
    public interface DetalleOrdenRepository extends JpaRepository<DetalleOrden, Long> {
}
