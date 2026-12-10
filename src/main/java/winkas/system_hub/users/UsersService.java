package winkas.system_hub.users;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.sector.Sector;
import winkas.system_hub.sector.SectorRepository;
import winkas.system_hub.users.dto.UsersRequest;
import winkas.system_hub.users.dto.UsersResponse;

@Service
public class UsersService {

    private final SectorRepository sectorRepository;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public UsersService(UsersRepository usersRepository, SectorRepository sectorRepository, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.sectorRepository = sectorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UsersResponse> findAll() {
        return usersRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public UsersResponse findById(Integer id) {

        Users users = usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        return toResponse(users);
}

    public UsersResponse findByName(String name) {
        
        Users users = usersRepository.findByName(name)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        return toResponse(users);
    }

    public UsersResponse create(UsersRequest request) {

        Sector sector = sectorRepository.findById(request.id_sector())
            .orElseThrow(() -> new ResourceNotFoundException("Nenhum setor foi encontrado"));

        Users users = new Users();

        users.setSector(sector);
        users.setName(request.name().trim());
        users.setEmail(request.email() != null && !request.email().isBlank() ? request.email().trim(): null);
        users.setPassword_hash(
            passwordEncoder.encode(request.password_hash())
        );
        users.is_active();

        Users saved = usersRepository.save(users);

        return toResponse(saved);
    }

    public UsersResponse update(UsersRequest request, Integer id) {
        
        Sector sector = sectorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhum setor foi encontrado"));

        Users users = usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        users.setSector(sector);
        users.setName(request.name().trim());
        users.setEmail(request.email().trim());
        users.setPassword_hash(request.password_hash());
        users.is_active();

        Users updateUser = usersRepository.save(users);

        return toResponse(updateUser);
    }

    public UsersResponse deactivate(Integer id) {
        Users user = usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        user.set_active(false);

        Users deactivateUser = usersRepository.save(user);
        return toResponse(deactivateUser);
    }

    public UsersResponse activate(Integer id) {
        Users user = usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        user.set_active(true);

        Users activateUser = usersRepository.save(user);
        return toResponse(activateUser);
    }

    public void delete(Integer id) {
        Users users = usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado."));

        usersRepository.delete(users);
    }

    private UsersResponse toResponse(Users users) {

        return new UsersResponse(
                    users.getSector().getId(),
                    users.getName(),
                    users.getEmail(),
                    users.is_active()
        );
    }
}
