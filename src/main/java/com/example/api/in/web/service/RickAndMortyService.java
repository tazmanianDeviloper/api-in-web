package com.example.api.in.web.service;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Service
public class RickAndMortyService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "https://rickandmortyapi.com/api/character";

    public String getCharacters() {
        ResponseEntity<String> response = restTemplate.getForEntity(API_URL, String.class);
        return response.getBody();  // returns the raw JSON as a String
    }
}

