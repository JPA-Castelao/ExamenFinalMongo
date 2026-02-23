package org.example.service;

import org.example.model.Exercicio;
import org.example.model.Inimigo;
import org.example.model.Protagonista;
import org.example.model.Videoxogo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String MONGO_BASE_URL = "http://localhost:8080/Mongo/probas/videoxogo";

    private static final String POSTGRES_BASE_URL = "http://localhost:8081/probas/videoxogo";


    //Mongo


    public Exercicio mongoInsertarExercicio(Exercicio exercicio) {
        try {
            String url = MONGO_BASE_URL + "/Insertar";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Exercicio> request = new HttpEntity<>(exercicio, headers);
            ResponseEntity<Exercicio> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Exercicio.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }


    public List<Exercicio> MongoBuscarTodo() {
        try {
            String url = MONGO_BASE_URL + "/LeerTodosExercicios";
            ResponseEntity<List<Exercicio>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Exercicio>>() {
                    });
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }

    public void MongoBorrarTodo() {
        try {
            String url = MONGO_BASE_URL + "/BorrarTodo";
            ResponseEntity<Void> response = restTemplate.exchange(
                    url, HttpMethod.DELETE, null, Void.class
            );
            System.out.println("Borrado completo con éxito.");
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint DELETE: " + e.getMessage());
        }
    }

    public Exercicio ModificarNomeExercicio(Exercicio exercicio, String nomeNovo) {

        exercicio.setNombre(nomeNovo);
        return mongoInsertarExercicio(exercicio);
    }


    //Postgres

    public List<Videoxogo> PGbuscarVideoxogoExemplo() {
        try {
            String url = POSTGRES_BASE_URL + "/VideoxogosEspadaMaestra";
            ResponseEntity<List<Videoxogo>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Videoxogo>>() {
                    });
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }

    public List<Videoxogo> PGBuscarProtagonistaId3() {
        try {
            String url = POSTGRES_BASE_URL + "/IDTres";
            ResponseEntity<List<Videoxogo>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Videoxogo>>() {
                    });
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }

    public List<Videoxogo> PGBuscarFrieza() {
        try {
            String url = POSTGRES_BASE_URL + "/VideoxogosFrieza";
            ResponseEntity<List<Videoxogo>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Videoxogo>>() {
                    });
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }

    public List<Videoxogo> PGBsucarVideoxogo2000() {
        try {
            String url = POSTGRES_BASE_URL + "/PublicadoAntes2000";
            ResponseEntity<List<Videoxogo>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Videoxogo>>() {
                    });
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error ao chamar ao endpoint: " + e.getMessage());
            return null;
        }
    }


}
