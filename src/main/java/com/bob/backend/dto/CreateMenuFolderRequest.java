package com.bob.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateMenuFolderRequest(
        UUID parentFolderId,
        @NotBlank
        @Size(max = 120)
        String name,
        @PositiveOrZero
        Integer sortOrder
) {
}
