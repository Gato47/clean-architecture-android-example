package presentation.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import data.api.ApiService;
import data.datasource.ProductRemoteDataSource;
import data.repository.ProductRepositoryImpl;
import domain.entity.Product;
import domain.usecase.GetProductsUseCase;
import presentation.viewmodel.ProductViewModel;

public class ProductActivity extends AppCompatActivity {

    private TextView txtOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        txtOutput = new TextView(this);
        setContentView(txtOutput);

        ApiService api = new ApiService();
        ProductRemoteDataSource ds = new ProductRemoteDataSource(api);
        ProductRepositoryImpl repo = new ProductRepositoryImpl(ds);
        GetProductsUseCase usecase = new GetProductsUseCase(repo);
        ProductViewModel vm = new ProductViewModel(usecase);

        List<Product> products = vm.loadProducts();

        StringBuilder sb = new StringBuilder();
        for(Product p : products){
            sb.append(p.getName())
              .append(" - S/.").append(p.getPrice())
              .append("
");
        }

        txtOutput.setText(sb.toString());
    }
}
