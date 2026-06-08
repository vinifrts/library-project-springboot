package com.biblioteca.emprestimo.client;

import com.biblioteca.emprestimo.dto.LeitorDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class UsuarioClient {

    private final RestTemplate restTemplate;
    private final String usuariosServiceUrl;

    public UsuarioClient(RestTemplate restTemplate,
                         @Value("${usuarios.service.url}") String usuariosServiceUrl) {
        this.restTemplate = restTemplate;
        this.usuariosServiceUrl = usuariosServiceUrl;
    }

    public LeitorDTO buscarLeitor(Integer idLeitor) {
        try {
            String url = usuariosServiceUrl + "/usuarios/leitores/" + idLeitor;
            return restTemplate.getForObject(url, LeitorDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
