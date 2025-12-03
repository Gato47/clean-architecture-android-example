package data.api;

import java.util.Arrays;
import java.util.List;
import data.model.ProductDto;

public class ApiService {

    public List<ProductDto> fetchProducts(){
        return Arrays.asList(
                new ProductDto(){{
                    id="1"; name="Gaseosa Coca Cola"; price=4.50;
                }},
                new ProductDto(){{
                    id="2"; name="Arroz Costeño"; price=3.80;
                }}
        );
    }
}
