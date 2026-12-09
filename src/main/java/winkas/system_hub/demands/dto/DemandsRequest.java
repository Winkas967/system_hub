package winkas.system_hub.demands.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DemandsRequest(

    @NotNull(message = "Informe o usuário")
    Integer id_users,

    @NotNull(message = "Informe o sistema")
    Integer id_system,

    @NotNull(message = "Informe a prioridade")
    Integer id_priority,

    @NotNull(message = "Informe o status")
    Integer id_status,

    @NotBlank(message = "Informe o título")
    String title,

    @NotBlank(message = "Informe a descrição")
    String description,

    @NotNull(message = "Informe o tempo final")
    OffsetDateTime deadline,

    OffsetDateTime completed_at
) {}
