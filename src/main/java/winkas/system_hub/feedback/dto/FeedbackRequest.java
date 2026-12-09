package winkas.system_hub.feedback.dto;

import jakarta.validation.constraints.*;

public record FeedbackRequest(
    
    @NotNull(message = "Informe o sistema")
    Integer id_system,

    @NotNull(message = "Informe a nota do sistema")
    @Min(1)
    @Max(5)
    int score,

    String name,

    String email,

    String description

) {}
