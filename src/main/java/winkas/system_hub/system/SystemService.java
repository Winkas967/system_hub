package winkas.system_hub.system;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.system.dto.SystemRequest;
import winkas.system_hub.system.dto.SystemResponse;

@Service
public class SystemService {

    private final SystemRepository systemRepository;

    public SystemService(SystemRepository systemRepository) {
        this.systemRepository = systemRepository;
    }

    public List<SystemResponse> findAll() {
        return systemRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public SystemResponse findById(Integer id) {

        Systems system = systemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado."));

        return toResponse(system);
    }

    public SystemResponse findByName(String name) {

        Systems system = systemRepository.findByName(name)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado."));

        return toResponse(system);
    }

    public SystemResponse create(SystemRequest request) {

        Systems system = new Systems();

        system.setName(request.name().trim());
        system.setDescription(request.description().trim());
        system.setLink(request.link().trim());
        system.set_active(true);

        Systems saved = systemRepository.save(system);

        return toResponse(saved);
    }

    public SystemResponse update(SystemRequest request, Integer id) {

        Systems system = systemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado."));

        system.setName(request.name().trim());
        system.setDescription(request.description().trim());
        system.setLink(request.link().trim());
        system.set_active(request.is_active());

        Systems updated = systemRepository.save(system);

        return toResponse(updated);
    }

    public SystemResponse deactivate(Integer id) {
        Systems system = systemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado"));
            
        system.set_active(false);

        Systems deactivateSystem = systemRepository.save(system);
        return toResponse(deactivateSystem);
    }

    public SystemResponse activate(Integer id) {
        Systems system = systemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado"));

        system.set_active(true);

        Systems activeSystem = systemRepository.save(system);
        return toResponse(activeSystem);
    }

    public void delete(Integer id) {

        Systems system = systemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado."));

        systemRepository.delete(system);
    }

    public SystemResponse toResponse(Systems system) {

        return new SystemResponse(
            system.getName(),
            system.getDescription(),
            system.getLink(),
            system.is_active()
        );
    }
}