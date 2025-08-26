package lalit.com.productcatlogservice_june2025.Clients;


import lalit.com.productcatlogservice_june2025.dtos.FakeProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class FakeStoreClient {

    @Autowired
    RestTemplateBuilder restTemplateBuilder;

    public FakeProductDTO postFakeProduct(FakeProductDTO fakeProductDTO) {
        RestTemplate restTemplate =restTemplateBuilder.build();
        ResponseEntity<FakeProductDTO> fakeProductDTO3= restTemplate.postForEntity("https://fakestoreapi.com/products", fakeProductDTO, FakeProductDTO.class );
        if(ValidateResponseEntities(fakeProductDTO3)){
            FakeProductDTO fakeProductDTO1 = fakeProductDTO3.getBody();
            return fakeProductDTO1;
        }
        return null;
    }

    public FakeProductDTO getFakeProduct(long id) {
        RestTemplate restTemplate =restTemplateBuilder.build();
        ResponseEntity<FakeProductDTO> fakeProductDTO3= restTemplate.getForEntity("https://fakestoreapi.com/products/{id}", FakeProductDTO.class , id);
        if(ValidateResponseEntities(fakeProductDTO3)){
            FakeProductDTO fakeProductDTO1 = fakeProductDTO3.getBody();
            return fakeProductDTO1;
        }
        return null;
    }

    public FakeProductDTO replaceFakeProduct(FakeProductDTO fakeProductDTO ,long id) {
        RestTemplate restTemplate =restTemplateBuilder.build();
        ResponseEntity<FakeProductDTO> fakeProductDTO3= putForEntity("https://fakestoreapi.com/products/{id}", fakeProductDTO ,FakeProductDTO.class,  id );
        if(ValidateResponseEntities(fakeProductDTO3)) {
            FakeProductDTO fakeProductDTO1 = fakeProductDTO3.getBody();
            return fakeProductDTO1;
        }
        return null;
    }

    public <T> ResponseEntity<T> putForEntity(String url, @Nullable Object request, Class<T> responseType, Object... uriVariables) throws RestClientException {
        RestTemplate restTemplate =restTemplateBuilder.build();
        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
        ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
        return restTemplate.execute(url, HttpMethod.PUT, requestCallback, responseExtractor, uriVariables);
    }

    public Boolean ValidateResponseEntities( ResponseEntity<FakeProductDTO> fakeProductDTO){

        if(fakeProductDTO !=null && fakeProductDTO.getStatusCode() == HttpStatus.valueOf(200)){
            return true;
        }
           return false;
    }
}
