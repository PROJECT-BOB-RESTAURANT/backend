package com.bob.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuFolderResponse {
    private UUID id;
    private UUID restaurantId;
    private UUID parentFolderId;
    private String name;
    private int sortOrder;
    private Instant createdAt;
}

