package cl.duoc.futbolmania.repository;

import cl.duoc.futbolmania.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
