package lalit.com.productcatlogservice_june2025.Controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import lalit.com.productcatlogservice_june2025.Models.Category;
import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Services.ProductServiceIN;
import lalit.com.productcatlogservice_june2025.dtos.CategoryDTO;
import lalit.com.productcatlogservice_june2025.dtos.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ProductController.class)
public class ProductControllerMVCTest {
   @Autowired
    private MockMvc mockMvc;

    @Qualifier("storageProductService")
    @MockBean
   private ProductServiceIN productServiceIN;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
   public void testGetAllProducts_RunSuccess() throws Exception {

       Product product = new Product();
       product.setTitle("Iphone 6");
       product.setId(1L);
       Category category = new Category();
       product.setCategory(category);
       List<Product> products = new ArrayList<>();
       products.add(product);

        ProductDTO productDTO = new ProductDTO();
        productDTO.setTitle("Iphone 6");
        productDTO.setId(1);
        CategoryDTO k = new CategoryDTO();
        k.setCategoryDesc(null);
        k.setId(0);
        productDTO.setCategory(k);
        List<ProductDTO> productDTOs = new ArrayList<>();

        productDTOs.add(productDTO);



       when(productServiceIN.getAllProducts()).thenReturn(products);

       String response = objectMapper.writeValueAsString(productDTOs);

       mockMvc.perform(get("/products")).andExpect(status().isOk()).andExpect(content().string(response));
   }

   @Test
   public void testCreateProduct_RunSuccessfully() throws Exception {
        Product product = new Product();
        product.setTitle("Iphone 6");
        product.setId(1L);

        when(productServiceIN.createProduct(any(Product.class))).thenReturn(product);
        ProductDTO productDTO = new ProductDTO();
        productDTO.setTitle("Iphone 6");
        productDTO.setId(1);
        CategoryDTO k = new CategoryDTO();
        productDTO.setCategory(k);
        String response = objectMapper.writeValueAsString(productDTO);
        mockMvc.perform(post("/products/add")
                        .content(response).contentType(MediaType.APPLICATION_JSON)
                ).andExpect(status().isCreated())
                .andExpect(content().string(response));
   }


}
