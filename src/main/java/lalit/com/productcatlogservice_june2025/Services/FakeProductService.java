package lalit.com.productcatlogservice_june2025.Services;

import lalit.com.productcatlogservice_june2025.Clients.FakeStoreClient;
import lalit.com.productcatlogservice_june2025.Controllers.ProductNotFoundException;
import lalit.com.productcatlogservice_june2025.Models.Category;
import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.dtos.FakeProductDTO;
import lalit.com.productcatlogservice_june2025.dtos.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FakeProductService implements ProductServiceIN {

     @Autowired
     FakeStoreClient fakeStoreClient;

    @Override
    public Product getProductById(long id) {
        FakeProductDTO fakenew = fakeStoreClient.getFakeProduct(id);
        return from(fakenew);
    }



    @Override
    public Product createProduct(Product product) {
        FakeProductDTO fakeProductDTO = from(product);
        FakeProductDTO fakenew = fakeStoreClient.postFakeProduct(fakeProductDTO);
        return from(fakenew);
    }

    @Override
    public Product replaceFakeProduct(Product product, long id) {
        FakeProductDTO fakeProductDTO = from(product);
        FakeProductDTO fakenew = fakeStoreClient.replaceFakeProduct(fakeProductDTO, id);
        return from(fakenew);
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product getProductDetailsByUser(Long id, Long userId) throws ProductNotFoundException {
        return null;
    }


    private FakeProductDTO from(Product F){
        FakeProductDTO p = new FakeProductDTO();
        p.setId(F.getId());
        p.setTitle(F.getTitle());
        p.setDescription(F.getDescription());
        p.setPrice(F.getPrice());
        if(F.getCategory() != null){
            p.setCategory(F.getCategory().getCategoryName());
        }

        return p;
    }

    private Product from(FakeProductDTO F){
        Product p = new Product();
        p.setId(F.getId());
        p.setTitle(F.getTitle());
        p.setDescription(F.getDescription());
        p.setPrice(F.getPrice());
        Category c = new Category();

        if(F.getCategory() != null){
           c.setCategoryName(F.getCategory());
        }

        p.setCategory(c);
        return p;
    }


}
