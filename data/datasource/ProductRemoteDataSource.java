package data.datasource;

import java.util.List;
import data.api.ApiService;
import data.model.ProductDto;

public class ProductRemoteDataSource {

    private final ApiService api;

    public ProductRemoteDataSource(ApiService api){
        this.api = api;
    }

    public List<ProductDto> getProducts(){
        return api.fetchProducts();
    }
}
