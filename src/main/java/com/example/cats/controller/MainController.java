package com.example.cats.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class MainController {

    private final RestTemplate restTemplate;

    public MainController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/cat")
    public String getCatImage() {
        String url = "https://api.thecatapi.com/v1/images/search";
        CatResponse[] response = restTemplate.getForObject(url, CatResponse[].class);
        if (response != null && response.length > 0) {
            String imageUrl = response[0].getUrl();
            return "<html><body><img src='" + imageUrl + "' alt='Cat Image'/></body></html>";
        } else {
            return "No cat image found";
        }
    }

}
