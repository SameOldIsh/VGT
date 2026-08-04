package com.vgt.backend.service;

import tools.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class RawgService {

	private final RestClient rawgRestClient;

	@Value("${rawg.api-key}")
	private String apiKey;

	public JsonNode getGames(String search) {
		if (!StringUtils.hasText(apiKey)) {
			throw new IllegalStateException("RAWG_API_KEY is not configured");
		}

		return rawgRestClient.get()
				.uri(uriBuilder -> {
					var request = uriBuilder
						.path("/games")
						.queryParam("key", apiKey)
						.queryParam("page", 1)
						.queryParam("page_size", 20);
				if(StringUtils.hasText(search)){
					request.queryParam("Search", search);
				}
				return request.build();
		})
		.retrieve()
		.body(JsonNode.class);
	}
}
