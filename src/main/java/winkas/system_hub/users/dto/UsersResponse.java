package winkas.system_hub.users.dto;

public record UsersResponse (
    int id_sector,
    String name,
    String email,
    boolean is_active
) {}
