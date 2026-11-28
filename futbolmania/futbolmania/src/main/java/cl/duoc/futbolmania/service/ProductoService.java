package cl.duoc.futbolmania.service;

import cl.duoc.futbolmania.model.Producto;
import cl.duoc.futbolmania.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto producto = buscar(id);

        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setPrecioOferta(datos.getPrecioOferta());
        producto.setOferta(datos.getOferta());
        producto.setStock(datos.getStock());
        producto.setStockCritico(datos.getStockCritico());
        producto.setImagenUrl(datos.getImagenUrl());
        producto.setActivo(datos.getActivo());
        producto.setCategoria(datos.getCategoria());

        return repository.save(producto);
    }

    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }
}
