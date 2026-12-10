package winkas.system_hub.status;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.status.dto.StatusRequest;
import winkas.system_hub.status.dto.StatusResponse;

@Service 
public class StatusService {
    
    private final StatusRepository statusRepository; 

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }

    public List<StatusResponse> findAll() {
        return statusRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public StatusResponse findByName(@PathVariable  String name) {
        Status status = statusRepository.findByName(name)
            .orElseThrow(() -> new ResourceNotFoundException("Status não encontrado."));

        return toResponse(status);
    }

    public StatusResponse create(StatusRequest request) {
        Status status = new Status();

        status.setName(request.name().trim());

        Status saved = statusRepository.save(status);

        return toResponse(saved);
    }

    public StatusResponse update(StatusRequest request, Integer id) {
        Status status = statusRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhum status encontrado"));

        status.setName(request.name().trim());

        Status updateStatus = statusRepository.save(status);

        return toResponse(updateStatus);
    }

    public StatusResponse deactivate(Integer id) {
        Status status = statusRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Status não encontrado"));

        status.set_active(false);

        Status deactivateStatus = statusRepository.save(status);
        return toResponse(deactivateStatus);
    }

    public StatusResponse activate(Integer id) {
        Status status = statusRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Status não encontrado"));

        status.set_active(true);

        Status activateStatus = statusRepository.save(status);
        return toResponse(activateStatus);
    }

    public void delete(Integer id) {
        Status status = statusRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhum status encontrado"));

        statusRepository.delete(status);
    }

    public StatusResponse toResponse(Status status) {

        return new StatusResponse(
            status.getName(),
            status.is_active(),
            status.getCreated_at()
        );
    }
}  
