package co.edu.ufps.citas;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MedicoClient {

    private final RestClient restClient;

    public MedicoClient(@Value ("${medicos.url}") String url){
        this.restClient = RestClient.create(url);
    }

    public MedicoDTO buscarMedicoPorId(Long id) {
        return restClient.get().uri("/medicos/{id}", id)
        .retrieve()
        .body(MedicoDTO.class);
    }
}