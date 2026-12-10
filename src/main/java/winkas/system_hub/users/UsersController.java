package winkas.system_hub.users;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import winkas.system_hub.users.dto.UsersRequest;
import winkas.system_hub.users.dto.UsersResponse;

@RestController 
@RequestMapping("/api/users")
public class UsersController {
    
    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping
    public List<UsersResponse> findAll() {
        return usersService.findAll();
    }

    @GetMapping("/{id}")
    public UsersResponse findById(@PathVariable Integer id) {
        return usersService.findById(id);
    }

    @GetMapping("/name/{name}")
    public UsersResponse findByName(@PathVariable String name) {
        return usersService.findByName(name);
    }

    @PostMapping 
    public UsersResponse create(@RequestBody UsersRequest request) {
        return usersService.create(request);
    }

    @PatchMapping("/deactivate/{id}")
    public UsersResponse deactivate(@PathVariable Integer id){
        return usersService.deactivate(id);
    }

    @PatchMapping("/activate/{id}")
    public UsersResponse activate(@PathVariable Integer id){
        return usersService.deactivate(id);
    }

    @PutMapping("/{id}")
    public UsersResponse update(
        @RequestBody UsersRequest request,
        @PathVariable Integer id) {

            return usersService.update(request, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        usersService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
