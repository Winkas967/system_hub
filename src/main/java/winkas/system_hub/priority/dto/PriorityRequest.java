package winkas.system_hub.priority.dto;

import jakarta.validation.constraints.*;

public record PriorityRequest(

    @NotBlank(message = "Informe a prioridade")
    String prioriry,

    @NotNull(message = "Informe o tempo de validade da prioridade")
    int end_date
) {}
