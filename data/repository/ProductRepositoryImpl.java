package data.repository;

import java.util.List;
import java.util.stream.Collectors;

import data.datasource.ProductRemoteDataSource;
import domain.entity.Product;
import domain.repository.ProductRepository;

public class ProductRepositoryImpl implements ProductRepository {

    private final ProductRemoteDataSource datasource;

    public ProductRepositoryImpl(ProductRemoteDataSource datasource){
        this.datasource = datasource;
    }

    @Override
    public List<Product> getProducts(){
        return datasource.getProducts()
                .stream()
                .map(dto -> new Product(dto.id, dto.name, dto.price))
                .collect(Collectors.toList());
    }
}
