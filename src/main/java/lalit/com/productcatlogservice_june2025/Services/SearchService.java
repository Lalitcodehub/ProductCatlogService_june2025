package lalit.com.productcatlogservice_june2025.Services;

import lalit.com.productcatlogservice_june2025.Models.Product;
import lalit.com.productcatlogservice_june2025.Repository.ProductRepository;
import lalit.com.productcatlogservice_june2025.dtos.SortParam;
import lalit.com.productcatlogservice_june2025.dtos.SortType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {
    @Autowired
    private ProductRepository productRepository;

        public List<Product> searchProduct(String keyword , Integer pageSize , Integer pageNo , List<SortParam> st) {
            Sort sortById = Sort.by( "id").descending();
            Sort overallSort = Sort.by("price").descending().and(sortById);

            Sort sort = null;
            if(!st.isEmpty()){
                if(st.get(0).getSortType().equals(SortType.ASC)){
                    sort = Sort.by(st.get(0).getSortCriteria());
                }else{
                    sort = Sort.by(st.get(0).getSortCriteria()).descending();
                }

                for(int i=1; i<st.size(); i++){
                    if(st.get(0).getSortType().equals(SortType.ASC)) {
                        sort = sort.and(Sort.by(st.get(i).getSortCriteria()));
                    }else{
                        sort = sort.and(Sort.by(st.get(i).getSortCriteria())).descending();
                    }
                }
            }


         return   productRepository.findByTitleContainingIgnoreCase(keyword , PageRequest.of(pageNo ,pageSize ,sort));

    }
}
