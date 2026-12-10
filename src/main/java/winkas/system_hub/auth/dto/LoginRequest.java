package winkas.system_hub.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

    @NotBlank(message = "Informe o nome de usuário")
    String name,

    @NotBlank(message = "Informe a senha")
    String password
) {}
