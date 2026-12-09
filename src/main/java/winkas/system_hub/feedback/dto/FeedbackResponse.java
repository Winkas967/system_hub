package winkas.system_hub.feedback.dto;

import java.time.OffsetDateTime;

public record FeedbackResponse(
    Integer id_system,
    int score,
    String name,
    String email,
    String description,
    OffsetDateTime created_at
) {
    
}
