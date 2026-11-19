package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record TVCanalDTO(
    @NotNull(message = "canal não pode estar em branco")
    Integer canal
) {}
