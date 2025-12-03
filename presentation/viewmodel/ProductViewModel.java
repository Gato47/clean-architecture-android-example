package presentation.viewmodel;

import java.util.List;

import domain.entity.Product;
import domain.usecase.GetProductsUseCase;

public class ProductViewModel {

    private final GetProductsUseCase getProductsUseCase;

    public ProductViewModel(GetProductsUseCase usecase){
        this.getProductsUseCase = usecase;
    }

    public List<Product> loadProducts(){
        return getProductsUseCase.execute();
    }
}
