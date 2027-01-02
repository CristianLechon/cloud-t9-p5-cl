package uce.edu.api.application.representation;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRepresentation {

    public Long id;

    public String nombre;

    public String descripcion;

    public String marca;

    public BigDecimal precio;

    public Integer stock;
}
