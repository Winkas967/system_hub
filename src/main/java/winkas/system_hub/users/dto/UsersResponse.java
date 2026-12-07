package winkas.system_hub.users.dto;

public record UsersResponse (
    Integer id,
    int id_sector,
    String name,
    String email,
    String password_hash,
    boolean is_active
) {}
