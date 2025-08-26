package lalit.com.productcatlogservice_june2025.Services;

import lalit.com.productcatlogservice_june2025.Controllers.ProductNotFoundException;
import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Models.Status;
import lalit.com.productcatlogservice_june2025.Repository.CategoryRepository;
import lalit.com.productcatlogservice_june2025.Repository.ProductRepository;
import lalit.com.productcatlogservice_june2025.dtos.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class StorageProductService implements ProductServiceIN {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    RestTemplate restTemplate;


    @Override
    public Product getProductById(long id) throws ProductNotFoundException {
        Optional<Product> product = productRepository.findById(id);
        if(product.get() == null){
            String result = String.format("Product Not Available for Given Id: {%d}", id);
            throw new ProductNotFoundException(result);
        }
        return product.get();
    }

    @Override
    public Product createProduct(Product product) {
        product.setStatus(Status.ACTIVE);
        productRepository.save(product);
        return product;
    }

    @Override
    public Product replaceFakeProduct(Product product, long id) throws ProductNotFoundException {
        Optional<Product> p = productRepository.findById(id);
        if(p.get() == null){
            String result = String.format("Product Not Available for Given Id: {%d}", id);
            throw new ProductNotFoundException(result);
        }
        product.setId(id);
        productRepository.save(product);
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

  @Override
    public Product getProductDetailsByUser(Long Id, Long productId) throws ProductNotFoundException {
       Optional<Product> p = productRepository.findById(productId);
       if(p.isEmpty()){
           return null;
       }

       UserDTO userDTO = restTemplate.getForEntity("http://UserAuthService/api/users/{Id}", UserDTO.class, Id).getBody();
        if(userDTO == null){
            return null;
        }

       return p.get();
    }


}
