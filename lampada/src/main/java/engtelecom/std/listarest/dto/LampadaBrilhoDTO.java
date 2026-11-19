package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record LampadaBrilhoDTO(
    @NotNull(message = "brilho não pode estar em branco")
    Integer brilho
)
{}