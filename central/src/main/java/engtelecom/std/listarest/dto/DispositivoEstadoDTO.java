package engtelecom.std.listarest.dto;

import java.util.Map;

public record DispositivoEstadoDTO(
    Long id,
    String tipo,
    Map<String, Object> estado
) {
}
