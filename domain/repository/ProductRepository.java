package domain.repository;

import java.util.List;
import domain.entity.Product;

public interface ProductRepository {
    List<Product> getProducts();
}
