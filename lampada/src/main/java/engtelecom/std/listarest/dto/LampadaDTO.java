package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record LampadaDTO(
    @NotNull(message = "estado não pode estar vazio")
    @NotNull(message = "brilho não pode estar vazio")
    int brilho, boolean ligada
) {}