package pl.edu.vistula.firstrestapispring.product.support.exception;

import org.springframework.stereotype.Component;

import java.util.function.Supplier;

@Component
public class ProductExceptionSupplier {
    public Supplier<ProductNotFoundException> notFound(Long id) {
        return () -> new ProductNotFoundException("Product with id=" + id + " not found");
    }
}
