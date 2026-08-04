package com.vgt.backend.controller;

import tools.jackson.databind.JsonNode;
import com.vgt.backend.service.RawgService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor

public class ApiController {

	private final RawgService rawgService;

	@GetMapping("/games")
	public JsonNode getGames(
		@RequestParam(required = false) String search
	) {
		return rawgService.getGames(search);
	}
}
