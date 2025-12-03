package domain.usecase;

import java.util.List;
import domain.entity.Product;
import domain.repository.ProductRepository;

public class GetProductsUseCase {

    private final ProductRepository repository;

    public GetProductsUseCase(ProductRepository repository){
        this.repository = repository;
    }

    public List<Product> execute(){
        return repository.getProducts();
    }
}
