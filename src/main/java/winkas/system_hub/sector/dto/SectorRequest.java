package winkas.system_hub.sector.dto;

import jakarta.validation.constraints.NotBlank;

public record SectorRequest(

    @NotBlank (message = "Informe o nome")
    String name
) {}
