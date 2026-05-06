package com.userService.client;


import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import reactor.core.publisher.Flux;
import reactor.util.retry.Retry;
import org.springframework.stereotype.Component;

import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.userService.entity.Products;

@Component
public class ProductClient {

	@Autowired
	private WebClient.Builder webClientBuilder;


    

	

	public List<Products> getProducts() {
//		return webClientBuilder
//				.build()
//				.get()
//				.uri("http://localhost:6061/product-service")
//				.retrieve()
//				.bodyToFlux(Products.class)
//				.collectList()
//				.block();
		try {
	        return webClientBuilder
	                .build()
	                .get()
	                .uri("http://PRODUCT-SERVICE/product-service")
	                .retrieve()
	                .bodyToFlux(Products.class)
	                // Retry 3 times with 2-second delay if service is unavailable
	                .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(2))
	                        .filter(throwable -> throwable instanceof WebClientResponseException.ServiceUnavailable))
	                // Fallback to empty list if still failing
	                .onErrorResume(WebClientResponseException.ServiceUnavailable.class, e -> {
	                    System.out.println("Product service unavailable, returning empty list");
	                    return Flux.empty();
	                })
	                .collectList()
	                .block(); // Blocking call since your method returns List
	    } catch (Exception e) {
	        System.out.println("Unexpected error fetching products: " + e.getMessage());
	        return List.of(); // Return empty list on any other exception
	    }
	}
	
}
