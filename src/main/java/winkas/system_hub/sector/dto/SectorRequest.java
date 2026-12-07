package winkas.system_hub.sector.dto;

import jakarta.validation.constraints.NotBlank;

public record SectorRequest(

    @NotBlank (message = "Informe o nome")
    String name,

    @NotBlank  (message = "Informe o status")
    boolean is_active
) {}
