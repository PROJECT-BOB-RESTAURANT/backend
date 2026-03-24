package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateMenuFolderRequest(
        UUID parentFolderId,
        @NullOrNotBlank
        @Size(max = 120)
        String name,
        @PositiveOrZero
        Integer sortOrder
) {
}
