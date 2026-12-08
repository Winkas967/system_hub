package winkas.system_hub.status.dto;

import java.time.OffsetDateTime;

public record StatusResponse(
    String name,
    boolean is_active,
    OffsetDateTime created_at
) {}
