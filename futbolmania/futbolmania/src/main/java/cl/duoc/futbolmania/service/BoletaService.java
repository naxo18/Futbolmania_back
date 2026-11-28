
package cl.duoc.futbolmania.service;

import cl.duoc.futbolmania.model.*;
import cl.duoc.futbolmania.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final DetalleBoletaRepository detalleRepository;

    public BoletaService(
            BoletaRepository boletaRepository,
            UsuarioRepository usuarioRepository,
            ProductoRepository productoRepository,
            DetalleBoletaRepository detalleRepository) {
        this.boletaRepository = boletaRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.detalleRepository = detalleRepository;
    }

    public List<Boleta> listar() {
        return boletaRepository.findAll();
    }

    public List<Boleta> listarPorUsuario(Long usuarioId) {
        return boletaRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public Boleta crear(Long usuarioId, List<Long> productosIds,
                        List<Integer> cantidades) {

        if (productosIds == null || cantidades == null ||
                productosIds.isEmpty() ||
                productosIds.size() != cantidades.size()) {
            throw new IllegalArgumentException("Detalles de compra inválidos");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Boleta boleta = new Boleta();
        boleta.setUsuario(usuario);
        boleta.setFecha(LocalDateTime.now());
        boleta.setEstado("PENDIENTE");
        boleta.setTotal(BigDecimal.ZERO);

        boleta = boletaRepository.save(boleta);

        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < productosIds.size(); i++) {

            int cantidad = cantidades.get(i);

            if (cantidad <= 0) {
                throw new IllegalArgumentException("Cantidad inválida");
            }

            Producto producto = productoRepository.findById(productosIds.get(i))
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (!Boolean.TRUE.equals(producto.getActivo())) {
                throw new IllegalArgumentException("Producto no disponible");
            }

            if (producto.getStock() < cantidad) {
                throw new IllegalArgumentException("Stock insuficiente");
            }

            BigDecimal precio = Boolean.TRUE.equals(producto.getOferta())
                    && producto.getPrecioOferta() != null
                    ? producto.getPrecioOferta()
                    : producto.getPrecio();

            BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(cantidad));

            producto.setStock(producto.getStock() - cantidad);
            productoRepository.save(producto);

            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(precio);
            detalle.setSubtotal(subtotal);

            detalleRepository.save(detalle);

            total = total.add(subtotal);
        }

        boleta.setTotal(total);
        return boletaRepository.save(boleta);
    }
}
