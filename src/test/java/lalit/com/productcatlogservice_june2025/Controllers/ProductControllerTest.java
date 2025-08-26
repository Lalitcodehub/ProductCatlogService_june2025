package lalit.com.productcatlogservice_june2025.Controllers;

import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Services.ProductServiceIN;
import lalit.com.productcatlogservice_june2025.dtos.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class ProductControllerTest {
    @Autowired
    private ProductController productController;
    @MockBean
    @Qualifier("storageProductService")
    private ProductServiceIN productService;

    @Test
    public void testGetProductById_ValidId() throws ProductNotFoundException {
        Long id = 1L;
        Product product = new Product();
        product.setId(id);
        product.setTitle("IPhone 6");

       when(productService.getProductById(id)).thenReturn(product);
        ResponseEntity<ProductDTO> productDTOResponseEntity = productController.getProductById(id);

        assertNotNull(productDTOResponseEntity);
        assertNotNull(productDTOResponseEntity.getBody());
        assertEquals(id, productDTOResponseEntity.getBody().getId());
        assertEquals("IPhone 6", productDTOResponseEntity.getBody().getTitle());
        verify(productService,times(1)).getProductById(id);
    }

    @Test
    public void testGetProductById_InvalidId() throws ProductNotFoundException {
        assertThrows(ProductNotFoundException.class, () -> productController.getProductById(-1L));
        verify(productService,times(0)).getProductById(-1L);
    }

}