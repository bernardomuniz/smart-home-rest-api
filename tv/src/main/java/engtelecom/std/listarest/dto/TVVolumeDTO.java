package engtelecom.std.listarest.dto;

import jakarta.validation.constraints.NotNull;

public record TVVolumeDTO(
    @NotNull(message = "volume não pode estar em branco")
    Integer volume
) {}
