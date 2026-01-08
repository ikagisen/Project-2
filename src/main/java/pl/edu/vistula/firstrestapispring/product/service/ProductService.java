package pl.edu.vistula.firstrestapispring.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.firstrestapispring.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestapispring.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestapispring.product.domain.Product;
import pl.edu.vistula.firstrestapispring.product.repository.ProductRepository;
import pl.edu.vistula.firstrestapispring.product.support.ProductMapper;
import pl.edu.vistula.firstrestapispring.product.support.exception.ProductExceptionSupplier;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;
    private final ProductExceptionSupplier exceptionSupplier;

    public ProductService(ProductRepository repo, ProductMapper mapper, ProductExceptionSupplier exceptionSupplier) {
        this.repo = repo;
        this.mapper = mapper;
        this.exceptionSupplier = exceptionSupplier;
    }

    public ProductResponse create(ProductRequest req) {
        Product saved = repo.save(mapper.toProduct(req));
        return mapper.toResponse(saved);
    }

    public List<ProductResponse> findAll() {
        return repo.findAll().stream().map(mapper::toResponse).toList();
    }

    public ProductResponse findById(Long id) {
        Product p = repo.findById(id).orElseThrow(exceptionSupplier.notFound(id));
        return mapper.toResponse(p);
    }

    public ProductResponse update(Long id, ProductRequest req) {
        Product p = repo.findById(id).orElseThrow(exceptionSupplier.notFound(id));
        p.setName(req.getName());
        Product saved = repo.save(p);
        return mapper.toResponse(saved);
    }

    public void delete(Long id) {
        Product p = repo.findById(id).orElseThrow(exceptionSupplier.notFound(id));
        repo.delete(p);
    }
}
