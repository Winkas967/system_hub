package winkas.system_hub.system.dto;

import jakarta.validation.constraints.*;

public record SystemRequest(

    @NotBlank(message = "Informe o nome do sistema")
    String name,

    String description,

    @NotBlank(message = "Informe o link do sistema")
    String link,

    @NotBlank(message = "Informe o status do sistema")
    boolean is_active
) {}
