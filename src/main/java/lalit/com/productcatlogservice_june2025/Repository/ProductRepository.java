package lalit.com.productcatlogservice_june2025.Repository;

import lalit.com.productcatlogservice_june2025.Models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
   List<Product> findProductByPriceBetween(Double price1 , Double price2);
   List<Product> findAllByOrderByPriceDesc();
   @Query("select p.title from Product p where p.id = ?1")
   String getmeNameOfProduct(long id);

   List<Product> findByTitleContainingIgnoreCase(String title , Pageable pageable);

}
