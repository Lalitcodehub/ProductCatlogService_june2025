package lalit.com.productcatlogservice_june2025.Repository;

import jakarta.transaction.Transactional;
import lalit.com.productcatlogservice_june2025.Models.Category;
import lalit.com.productcatlogservice_june2025.Models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CategoryRepositoryTest {
    @Autowired
private CategoryRepository repository;

    @Test
    @Transactional
    public void testLoading(){
        Optional<Category> category = repository.findById(2L);
        for(Product product : category.get().getProducts()){
            System.out.println(product.getTitle());
        }
    }

    @Test
    @Transactional
    public void testLoadingAll(){
        List<Category> category = repository.findAll();
        for(Category category1 : category){
            for(Product product : category1.getProducts()){
                System.out.println(product.getTitle());
            }
        }
    }


}