package winkas.system_hub.system_users;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.system.SystemRepository;
import winkas.system_hub.system.Systems;
import winkas.system_hub.system_users.dto.System_usersRequest;
import winkas.system_hub.system_users.dto.System_usersResponse;
import winkas.system_hub.users.Users;
import winkas.system_hub.users.UsersRepository;

@Service
public class System_usersService {
    
    private final System_usersRepository system_usersRepository;
    private final UsersRepository usersRepository;
    private final SystemRepository systemRepository;

    public System_usersService(System_usersRepository system_usersRepository, UsersRepository usersRepository, SystemRepository systemRepository) {
        this.system_usersRepository = system_usersRepository;
        this.usersRepository = usersRepository;
        this.systemRepository = systemRepository;
    }

    public List<System_usersResponse> findAll() {
        return system_usersRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public System_usersResponse create(System_usersRequest request) {

        Systems system = systemRepository.findById(request.id_system())
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado"));

        Users users = usersRepository.findById(request.id_users())
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado"));

        System_users system_users = new System_users();

        system_users.setSystem(system);
        system_users.setUsers(users);

        System_users create = system_usersRepository.save(system_users);

        return toResponse(create);
    }

    public System_usersResponse toResponse(System_users system_users) {

        return new System_usersResponse(
            system_users.getUsers().getId(),
            system_users.getSystem().getId()
        );
    }
}

