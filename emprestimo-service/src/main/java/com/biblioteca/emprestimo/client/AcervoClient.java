package com.biblioteca.emprestimo.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.biblioteca.emprestimo.dto.ExemplarDTO;

@Component
public class AcervoClient {

    private final RestTemplate restTemplate;
    private final String acervoServiceUrl;

    public AcervoClient(RestTemplate restTemplate,
                        @Value("${acervo.service.url}") String acervoServiceUrl) {
        this.restTemplate = restTemplate;
        this.acervoServiceUrl = acervoServiceUrl;
    }

    public ExemplarDTO buscarExemplar(Long idExemplar) {
        try {
            String url = acervoServiceUrl + "/exemplares/" + idExemplar;
            return restTemplate.getForObject(url, ExemplarDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public void atualizarStatusExemplar(Long idExemplar, String novoStatus) {
        String url = acervoServiceUrl + "/exemplares/" + idExemplar + "/status?status=" + novoStatus;
        ExemplarDTO dto = new ExemplarDTO();
        dto.setId(idExemplar);
        dto.setStatus(novoStatus);
        HttpEntity<ExemplarDTO> request = new HttpEntity<>(dto);
        restTemplate.exchange(url, HttpMethod.PUT, request, ExemplarDTO.class);
    }
}
