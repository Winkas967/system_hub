package winkas.system_hub.system.dto;

public record SystemResponse(
    String name,
    String description,
    String link,
    boolean is_active
) {}
