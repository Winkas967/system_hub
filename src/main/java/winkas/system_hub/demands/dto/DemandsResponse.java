package winkas.system_hub.demands.dto;

import java.time.OffsetDateTime;

public record DemandsResponse(
    Integer id_users,
    Integer id_system,
    Integer id_priority,
    Integer id_status,
    String title,
    String description,
    OffsetDateTime deadline,
    OffsetDateTime completed_at,
    OffsetDateTime created_at
) {}
