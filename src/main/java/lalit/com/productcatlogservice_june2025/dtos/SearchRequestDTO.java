package lalit.com.productcatlogservice_june2025.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class SearchRequestDTO {
    private String query;
    private Integer pageSize;
    private Integer pageNo;
    private List<SortParam> sortParamList = new ArrayList<>();

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public List<SortParam> getSortParamList() {
        return sortParamList;
    }

    public void setSortParamList(List<SortParam> sortParamList) {
        this.sortParamList = sortParamList;
    }
}
