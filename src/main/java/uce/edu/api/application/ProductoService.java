package uce.edu.api.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.api.application.representation.ProductoRepresentation;
import uce.edu.api.domain.Producto;
import uce.edu.api.infraestructure.ProductoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public List<ProductoRepresentation> listarTodos(){
        List<ProductoRepresentation> lista = new ArrayList<>();

        for (Producto producto: this.productoRepository.listAll()){
            lista.add(mapperToPR(producto));
        }
        return lista;
    }

    public Optional<ProductoRepresentation> buscarPorId(Long id){
        return Optional.ofNullable(this.productoRepository.findById(id))
                .map(this::mapperToPR);
    }

    public void crear(ProductoRepresentation productoRepresentation){
        this.productoRepository.persist(mapperToProducto(productoRepresentation));
    }

    public Optional<ProductoRepresentation> actualizar(Long id, ProductoRepresentation pr){
        return Optional.ofNullable(this.productoRepository.findById(id))
                .map(producto -> {
                    producto.setNombre(pr.getNombre());
                    producto.setDescripcion(pr.getDescripcion());
                    producto.setMarca(pr.getMarca());
                    producto.setPrecio(pr.getPrecio());
                    producto.setStock(pr.getStock());
                    return mapperToPR(producto);
                });
    }

    public Optional<ProductoRepresentation> actualizarParcial(Long id, ProductoRepresentation pr){
        return Optional.ofNullable(this.productoRepository.findById(id))
                .map(producto -> {
                    if (pr.getNombre() != null) producto.setNombre(pr.getNombre());
                    if (pr.getDescripcion() != null) producto.setDescripcion(pr.getDescripcion());
                    if (pr.getMarca() != null) producto.setMarca(pr.getMarca());
                    if (pr.getPrecio() != null) producto.setPrecio(pr.getPrecio());
                    if (pr.getStock() != null) producto.setStock(pr.getStock());
                    return mapperToPR(producto);
                });
    }

    public Optional<Boolean> eliminar(Long id){
        return Optional.ofNullable(this.productoRepository.findById(id))
                .map(producto -> {
                    this.productoRepository.deleteById(id);
                    return true;
                });
    }

    private ProductoRepresentation mapperToPR(Producto producto) {
        ProductoRepresentation dto = new ProductoRepresentation();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setMarca(producto.getMarca());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        return dto;
    }

    private Producto mapperToProducto(ProductoRepresentation productoDto) {
        Producto producto = new Producto();
        producto.setNombre(productoDto.getNombre());
        producto.setDescripcion(productoDto.getDescripcion());
        producto.setMarca(productoDto.getMarca());
        producto.setPrecio(productoDto.getPrecio());
        producto.setStock(productoDto.getStock());
        return producto;
    }
}
