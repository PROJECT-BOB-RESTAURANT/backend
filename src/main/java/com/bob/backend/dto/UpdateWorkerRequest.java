package com.bob.backend.dto;

import com.bob.backend.model.WorkerRole;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateWorkerRequest {
    @Pattern(regexp = ".*\\S.*")
    @Size(max = 120)
    private String name;

    private WorkerRole role;
}


