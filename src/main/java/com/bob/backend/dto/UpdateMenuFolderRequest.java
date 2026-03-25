package com.bob.backend.dto;

import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateMenuFolderRequest {
    private UUID parentFolderId;

    @NullOrNotBlank
    @Size(max = 120)
    private String name;

    @PositiveOrZero
    private Integer sortOrder;
}
