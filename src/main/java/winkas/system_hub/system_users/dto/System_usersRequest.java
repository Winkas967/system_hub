package winkas.system_hub.system_users.dto;

import jakarta.validation.constraints.NotNull;

public record System_usersRequest(

    @NotNull(message = "Informe o usuário")
    Integer id_users,

    @NotNull(message = "Informe o sistema")
    Integer id_system

) {}
