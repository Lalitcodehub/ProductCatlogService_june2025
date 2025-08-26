package lalit.com.productcatlogservice_june2025.Repository;

import lalit.com.productcatlogservice_june2025.Models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
   public void testQueries(){
//       List<Product> opt = productRepository.findAllByOrderByPriceDesc();
//       for (Product p : opt) {
//           System.out.println(p.getPrice());
//       }
        System.out.println(productRepository.getmeNameOfProduct(1l));
   }
}