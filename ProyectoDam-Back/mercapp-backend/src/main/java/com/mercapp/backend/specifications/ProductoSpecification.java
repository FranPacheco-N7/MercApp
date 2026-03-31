package com.mercapp.backend.specifications;
import com.mercapp.backend.entities.Producto;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
public class ProductoSpecification {

    public static Specification<Producto> filtro(
            String texto, Double min, Double max, Long categoriaId, Long subCategoriaId
    ) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (texto != null && !texto.isEmpty()) {
                predicates.add(cb.like(
                        cb.lower(root.get("nombre")),
                        "%" + texto.toLowerCase() + "%"
                ));
            }

            if (min != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("precio"), min));
            }

            if (max != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("precio"), max));
            }

            if (categoriaId != null) {
                predicates.add(cb.equal(root.get("categoria").get("id"), categoriaId));
            }

            if (subCategoriaId != null && subCategoriaId > 0) {
                predicates.add(cb.equal(root.get("subcategoria").get("id"), subCategoriaId));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
