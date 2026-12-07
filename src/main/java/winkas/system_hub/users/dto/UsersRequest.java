package winkas.system_hub.users.dto;

import jakarta.validation.constraints.*;

public record UsersRequest (

    @NotBlank(message = "Informe o setor")
    int id_sector,

    @NotBlank(message = "Informe o nome")
    String name,

    @NotBlank(message = "Informe o email")
    String email,

    @NotBlank(message = "Informe a senha")
    String password_hash,

    @NotBlank(message = "Informe o status")
    boolean is_active
) {}
