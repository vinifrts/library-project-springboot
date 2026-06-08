package com.biblioteca.emprestimo.client;

import com.biblioteca.emprestimo.dto.LeitorDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class UsuariosClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public UsuariosClient(RestTemplate restTemplate,
                          @Value("${usuarios.service.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public LeitorDTO buscarLeitor(Integer idLeitor) {
        try {
            String url = baseUrl + "/usuarios/leitores/" + idLeitor;
            return restTemplate.getForObject(url, LeitorDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
