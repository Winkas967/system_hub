package winkas.system_hub.users.dto;

public record UsersResponse (
    Integer id_sector,
    String name,
    String email,
    boolean is_active
) {}
