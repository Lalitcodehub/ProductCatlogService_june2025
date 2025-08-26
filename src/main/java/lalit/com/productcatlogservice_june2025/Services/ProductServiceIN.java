package lalit.com.productcatlogservice_june2025.Services;

import lalit.com.productcatlogservice_june2025.Controllers.ProductNotFoundException;
import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.dtos.FakeProductDTO;
import lalit.com.productcatlogservice_june2025.dtos.ProductDTO;

import java.util.List;

public interface ProductServiceIN {
    Product getProductById(long id) throws ProductNotFoundException;
    Product createProduct(Product product);
    Product replaceFakeProduct( Product product , long id ) throws ProductNotFoundException;
    List<Product> getAllProducts();
    Product getProductDetailsByUser(Long id,Long userId) throws ProductNotFoundException;
}
