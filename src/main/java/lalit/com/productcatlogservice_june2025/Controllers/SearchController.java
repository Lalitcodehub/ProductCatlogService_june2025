package lalit.com.productcatlogservice_june2025.Controllers;

import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Services.SearchService;
import lalit.com.productcatlogservice_june2025.dtos.SearchRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/search")
@RestController
public class SearchController {

    @Autowired
    private SearchService searchService;

    @PostMapping
    public List<Product> searchProduct(@RequestBody SearchRequestDTO searchRequestDTO) {
        return searchService.searchProduct(searchRequestDTO.getQuery() ,
                searchRequestDTO.getPageSize()
                ,searchRequestDTO.getPageNo() , searchRequestDTO.getSortParamList());
    }


}
