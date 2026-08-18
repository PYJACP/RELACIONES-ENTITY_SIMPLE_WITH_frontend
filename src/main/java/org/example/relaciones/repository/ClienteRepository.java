package org.example.relaciones.repository;
import org.example.relaciones.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente,Long>{
}
