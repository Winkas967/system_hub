package winkas.system_hub.users.dto;

public record UsersResponse (
    Integer id,
    String name,
    String email,
    String password_hash,
    boolean is_active
) {}
