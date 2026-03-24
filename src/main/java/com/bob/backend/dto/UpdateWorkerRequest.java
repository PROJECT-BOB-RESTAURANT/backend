package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import com.bob.backend.validation.NullOrNotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateWorkerRequest {
    @NullOrNotBlank
    @Size(max = 120)
    private String name;

    private WorkerRole role;
}
