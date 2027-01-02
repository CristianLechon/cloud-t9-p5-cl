package uce.edu.api.infraestructure;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.api.domain.Producto;

@ApplicationScoped
public class ProductoRepository implements PanacheRepositoryBase<Producto, Long> {
}
