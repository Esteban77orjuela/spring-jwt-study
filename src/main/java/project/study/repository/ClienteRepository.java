package project.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.study.entity.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {



}
