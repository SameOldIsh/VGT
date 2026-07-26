package com.vgt.backend.service;

import tools.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class RawgService {

	private final RestClient rawgRestClient;

	@Value("${rawg.api-key}")
	private String apiKey;

	public JsonNode getGames() {
		return rawgRestClient.get()
				.uri(uriBuilder -> uriBuilder
						.path("/games")
						.queryParam("key", apiKey)
						.queryParam("dates", "2026-07-01,2026-07-30")
						.queryParam("ordering", "released")
						.queryParam("page", 1)
						.queryParam("page_size", 100)
						.queryParam("platforms", "18,186,1,187,7")
						.build())
				.retrieve()
				.body(JsonNode.class);
	}
}
