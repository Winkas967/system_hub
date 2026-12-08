package winkas.system_hub.system;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.system.dto.SystemRequest;
import winkas.system_hub.system.dto.SystemResponse;

@Service 
public class SystemService {
    
    private final SystemRepository systemRepository;

    public SystemService(SystemRepository systemRepository) {
        this.systemRepository = systemRepository;
    }

    public List<SystemResponse> findAll() {
        return  systemRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public SystemResponse findById(Integer id) {

        System system = systemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Sistema não encontrado."));

        return toResponse(system);
    }

    public SystemResponse findByName(String name) {

        System system = systemRepository.findByName(name)
            .orElseThrow(() -> new RuntimeException("Sistema não encontrado."));

        return toResponse(system);
    }

    public SystemResponse create(SystemRequest request) {

        System system = new System();

        system.setName(request.name());
        system.setDescription(request.description());
        system.setLink(request.link());
        system.is_active();

        System saved = systemRepository.save(system);

        return toResponse(saved);
    }

    public SystemResponse update(SystemRequest request, Integer id) {

        System system = systemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Sistema não encontrado."));

        system.setName(request.name().trim());
        system.setDescription(request.description().trim());
        system.setLink(request.link().trim());
        system.is_active();

        System updateSystem = systemRepository.save(system);

        return toResponse(updateSystem);
    }

    public void delete(Integer id) {
        System system = systemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Sistema não encontrado."));

        systemRepository.delete(system);
    }

    public SystemResponse toResponse(System system) {

        return new SystemResponse(
            system.getName(),
            system.getDescription(),
            system.getLink(),
            system.is_active()
        );
    }
}


