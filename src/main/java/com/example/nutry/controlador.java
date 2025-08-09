package com.example.nutry;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;



@RestController
public class controlador {
    
    @Value("${gemini.api.key}") 
    String apiKey;

    Client client = Client.builder()
    .apiKey("AIzaSyAWeaqUwqqLeqKCwqLS01j9dIyC3yLCNNw")
    .build();
    
    


@PostMapping("/path")
public Map<String, String> chat(@RequestBody String texto) {
    GenerateContentResponse response = client.models.generateContent(
        "gemini-2.5-flash",
        "Quiero que me des la lista de ingredientes no saludables..." + texto,
        null);

    Map<String, String> result = new HashMap<>();
    result.put("resultado", response.text());
    return result;
}
    
    
}
