package winkas.system_hub.priority;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.priority.dto.PriorityRequest;
import winkas.system_hub.priority.dto.PriorityResponse;

@Service 
public class PriorityService {
    
    private final PriorityRepository priorityRepository;

    public PriorityService(PriorityRepository priorityRepository) {
        this.priorityRepository = priorityRepository;
    }

    public List<PriorityResponse> findAll() {
        return priorityRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public PriorityResponse findByPriority(String prioriry) {
        Priority priority =  priorityRepository.findByPriority(prioriry)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhuma prioridade encontrada."));

        return toResponse(priority);
    }

    public PriorityResponse create (PriorityRequest request) {

        Priority priority = new Priority();

        priority.setPriority(request.prioriry().trim());
        priority.setEnd_date(request.end_date());

        Priority saved = priorityRepository.save(priority);

        return toResponse(saved);
    }

    public PriorityResponse update(PriorityRequest request, String prioriry) {

        Priority priority = priorityRepository.findByPriority(prioriry)
            .orElseThrow(() ->  new ResourceNotFoundException("Nenhuma prioridade foi encontrada"));

        priority.setPriority(request.prioriry().trim());
        priority.setEnd_date(request.end_date());

        Priority updatePriority = priorityRepository.save(priority);

        return toResponse(updatePriority);
    }

    public void delete(Integer id) {
        Priority priority = priorityRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Prioridade não encontrada"));

        priorityRepository.delete(priority);
    }

    public PriorityResponse toResponse(Priority priority) {
        return new PriorityResponse(
                    priority.getPriority(),
                    priority.getEnd_date()
        );
    }
}
