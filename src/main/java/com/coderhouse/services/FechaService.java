package com.coderhouse.services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class FechaService {

	private static final String URL = "http://worldclockapi.com/api/json/utc/now";
	
	public LocalDateTime obtenerFecha() {
		try {
			HttpClient cliente = HttpClient.newHttpClient();
			
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(URL)).GET().build();
			
			HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
			
			ObjectMapper mapper = new ObjectMapper();
			
			JsonNode root = mapper.readTree(response.body());
			
			String fecha = root.get("currentDateTime").asText();
			
			fecha = fecha.replace("Z", "");
			
			return LocalDateTime.parse(fecha);
		} catch (Exception e) {
			System.out.println("Error al obtener fecha de API, usando fallback: " + e.getMessage());
			return LocalDateTime.now();
		}
	}
	
}
