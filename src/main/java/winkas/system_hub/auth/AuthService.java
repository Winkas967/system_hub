package winkas.system_hub.auth;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import winkas.system_hub.auth.dto.LoginRequest;
import winkas.system_hub.auth.dto.LoginResponse;
import winkas.system_hub.security.JwtService;
import winkas.system_hub.users.Users;
import winkas.system_hub.users.UsersRepository;

@Service
public class AuthService {
    
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
        UsersRepository usersRepository,
        PasswordEncoder passwordEncoder,
        JwtService jwtService
    ) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

    Users user = usersRepository.findByName(request.name())
        .orElseThrow(() ->
            new BadCredentialsException("Usuário ou senha inválidos")
        );

    if (!user.is_active() || !user.getSector().is_active()) {
        throw new BadCredentialsException("Usuário ou senha inválidos");
    }

    if (!passwordEncoder.matches(
        request.password(),
        user.getPassword_hash()
    )) {
        throw new BadCredentialsException("Usuário ou senha inválidos");
    }

    String token = jwtService.generateToken(user.getName());

    return new LoginResponse(token, "Bearer");
    }
}