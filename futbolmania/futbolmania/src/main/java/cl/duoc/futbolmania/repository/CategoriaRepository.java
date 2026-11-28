package cl.duoc.futbolmania.repository;

import cl.duoc.futbolmania.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
