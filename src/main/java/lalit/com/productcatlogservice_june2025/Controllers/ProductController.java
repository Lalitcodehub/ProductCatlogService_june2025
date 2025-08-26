package lalit.com.productcatlogservice_june2025.Controllers;

import lalit.com.productcatlogservice_june2025.Models.Category;
import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Services.ProductServiceIN;

import lalit.com.productcatlogservice_june2025.dtos.CategoryDTO;

import lalit.com.productcatlogservice_june2025.dtos.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    @Qualifier("storageProductService")
    ProductServiceIN productService;


    @GetMapping("/products/{userId}/{productId}")
    public ProductDTO getProductIdBaseOnUser(@PathVariable Long userId, @PathVariable Long productId) throws ProductNotFoundException {
        return from( productService.getProductDetailsByUser(userId,productId));
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        List<ProductDTO> pd = new ArrayList<ProductDTO>();
        productService.getAllProducts().forEach(p -> {
            pd.add(from(p));
        });
       return new ResponseEntity<>(pd , HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("id") long id) throws ProductNotFoundException {
         if(id <= 0){
           throw new ProductNotFoundException("Product Id must be greater than 0");
         }
        ProductDTO productDTO =  from(productService.getProductById(id));

        return new ResponseEntity<ProductDTO>(productDTO, HttpStatus.OK);
    }

    @PostMapping("/products/add")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO p){
        ProductDTO productDTO =  from(productService.createProduct(from(p)));
        return new ResponseEntity<ProductDTO>(productDTO, HttpStatus.CREATED);
    }


    @PutMapping("/products/replace/{id}")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO p , @PathVariable("id") long id) throws ProductNotFoundException {
        ProductDTO productDTO = from(productService.replaceFakeProduct(from(p) , id));
        return new ResponseEntity<ProductDTO>(productDTO, HttpStatus.OK);
    }

    private ProductDTO from(Product pn){
        ProductDTO pd = new ProductDTO();
        pd.setId(pn.getId());
        pd.setDescription(pn.getDescription());
        pd.setPrice(pn.getPrice());
        pd.setTitle(pn.getTitle());
        pd.setQuantity(pn.getQuantity());
        CategoryDTO g = new CategoryDTO();
        if(pn.getCategory() != null){
           g.setCategoryName(pn.getCategory().getCategoryName());
           g.setId(pn.getCategory().getId());
           g.setCategoryDesc(pn.getCategory().getCategoryDesc());
        }
        pd.setCategory(g);
        return pd ;
    }

    private Product from(ProductDTO F){
        Product p = new Product();
        p.setId(F.getId());
        p.setTitle(F.getTitle());
        p.setDescription(F.getDescription());
        p.setPrice(F.getPrice());
        Category c = new Category();
        if(F.getCategory() != null){
            c.setCategoryName(F.getCategory().getCategoryName());
             c.setId(F.getCategory().getId());
             c.setCategoryDesc(F.getCategory().getCategoryDesc());

        }
        p.setCategory(c);
        return p;
    }
}
