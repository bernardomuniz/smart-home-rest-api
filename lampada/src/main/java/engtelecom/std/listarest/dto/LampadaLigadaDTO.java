package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record LampadaLigadaDTO(
    @NotNull(message = "estadp não pode estar em branco")
    Boolean ligada
) 
{}
