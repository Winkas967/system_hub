package winkas.system_hub.system_users;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import winkas.system_hub.system_users.dto.System_usersRequest;
import winkas.system_hub.system_users.dto.System_usersResponse;

@RestController
@RequestMapping("/api/system_users")
public class System_usersController {
    private final System_usersService system_usersService;

    public System_usersController(System_usersService system_usersService) {
        this.system_usersService = system_usersService;
    }

    @GetMapping
    public List<System_usersResponse> findAll() {
        return system_usersService.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public System_usersResponse create(@RequestBody System_usersRequest request) {
        return system_usersService.create(request);
    }
}
