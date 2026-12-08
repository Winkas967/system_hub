package winkas.system_hub.status.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(

    @NotBlank(message = "Informe o status")
    String name,

    @NotNull(message = "Informe o status")
    boolean is_active,

    @NotNull(message = "Informe a data")
    OffsetDateTime created_at
) {}
