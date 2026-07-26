package com.vgt.backend.dto;

import com.vgt.backend.entity.Item;
import java.time.Instant;

public record ItemResponse(
		Long id,
		String name,
		String description,
		Instant createdAt,
		Instant updatedAt
) {
	public static ItemResponse from(Item item) {
		return new ItemResponse(
				item.getId(),
				item.getName(),
				item.getDescription(),
				item.getCreatedAt(),
				item.getUpdatedAt()
		);
	}
}
