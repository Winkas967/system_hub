package winkas.system_hub.status.dto;


import jakarta.validation.constraints.NotBlank;

public record StatusRequest(

    @NotBlank(message = "Informe o status")
    String name
) {}
