package winkas.system_hub.auth.dto;

public record LoginResponse(
    String token,
    String type
) {}
