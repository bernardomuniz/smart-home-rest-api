package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record TVLigadaDTO (
    @NotNull(message = "estado não pode estar em branco")
    Boolean ligada
)
{}
