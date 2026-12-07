package winkas.system_hub.users;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.users.dto.UsersRequest;
import winkas.system_hub.users.dto.UsersResponse;

@Service
public class UsersService {

    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public List<UsersResponse> findAll() {
        return usersRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public List<UsersResponse> findById(Integer id) {
        return usersRepository.findById(id)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public List<UsersResponse> findByName(String name) {
        return usersRepository.findByName(name)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public UsersResponse create(UsersRequest request) {

        Users users = new Users();

        users.setId_sector(request.id_sector());
        users.setName(request.name().trim());
        users.setEmail(request.email().trim());
        users.setPassword_hash(request.password_hash());
        users.is_active();

        Users saved = usersRepository.save(users);

        return toResponse(saved);
    }

    public UsersResponse update(UsersRequest request, Integer id) {
        
        Users users = usersRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        users.setName(request.name().trim());
        users.setEmail(request.email().trim());
        users.setPassword_hash(request.password_hash());
        users.is_active();

        Users updateUser = usersRepository.save(users);

        return toResponse(updateUser);
    }

    public void delete(Integer id) {
        Users users = usersRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        usersRepository.delete(users);
    }

    private UsersResponse toResponse(Users users) {

        return new UsersResponse(
                    users.getId(),
                    users.getId_sector(),
                    users.getName(),
                    users.getEmail(),
                    users.getPassword_hash(),
                    users.is_active()
        );
    }
}
