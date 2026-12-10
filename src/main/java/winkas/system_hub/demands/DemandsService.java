package winkas.system_hub.demands;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.demands.dto.DemandsRequest;
import winkas.system_hub.demands.dto.DemandsResponse;
import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.priority.PriorityRepository;
import winkas.system_hub.status.StatusRepository;
import winkas.system_hub.system.SystemRepository;
import winkas.system_hub.system.Systems;
import winkas.system_hub.users.Users;
import winkas.system_hub.priority.Priority;
import winkas.system_hub.status.Status;
import winkas.system_hub.users.UsersRepository;

@Service
public class DemandsService {
    
    private final DemandsRepository demandsRepository;
    private final UsersRepository usersRepository;
    private final SystemRepository systemsRepository;
    private final PriorityRepository priorityRepository;
    private final StatusRepository statusRepository;

    public DemandsService(
        DemandsRepository demandsRepository,
        UsersRepository usersRepository,
        SystemRepository systemRepository,
        PriorityRepository priorityRepository,
        StatusRepository statusRepository
    ) {
        this.demandsRepository = demandsRepository;
        this.usersRepository = usersRepository;
        this.systemsRepository = systemRepository;
        this.priorityRepository = priorityRepository;
        this.statusRepository = statusRepository;
    }

    public List<DemandsResponse> findAll() {
        return demandsRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public DemandsResponse findById(Integer id) {
        Demands demands = demandsRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhuma demanda foi encontrada"));

        return toResponse(demands);
    }

    
public DemandsResponse create(DemandsRequest request) {

    Users users = usersRepository.findById(request.id_users())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum usuário encontrado"));

    Systems systems = systemsRepository.findById(request.id_system())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum sistema encontrado"));

    Priority priority = priorityRepository.findById(request.id_priority())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhuma prioridade encontrada"));

    Status status = statusRepository.findById(request.id_status())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum status encontrado"));

    OffsetDateTime createdAt = OffsetDateTime.now();

    OffsetDateTime deadline = createdAt.plusHours(
        priority.getEnd_date()
    );

    Demands demands = new Demands();

    demands.setUsers(users);
    demands.setSystem(systems);
    demands.setPriority(priority);
    demands.setStatus(status);
    demands.setTitle(request.title().trim());
    demands.setDescription(request.description().trim());

    demands.setCreated_at(createdAt);
    demands.setDeadline(deadline);
    demands.setCompleted_at(null);

    Demands createDemands = demandsRepository.save(demands);

    return toResponse(createDemands);
}


    
public DemandsResponse update(DemandsRequest request, Integer id) {

    Demands demands = demandsRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Nenhuma demanda encontrada"));

    Users users = usersRepository.findById(request.id_users())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum usuário encontrado"));

    Systems systems = systemsRepository.findById(request.id_system())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum sistema encontrado"));

    Priority priority = priorityRepository.findById(request.id_priority())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhuma prioridade encontrada"));

    Status status = statusRepository.findById(request.id_status())
        .orElseThrow(() -> new ResourceNotFoundException("Nenhum status encontrado"));

    demands.setUsers(users);
    demands.setSystem(systems);
    demands.setPriority(priority);
    demands.setStatus(status);
    demands.setTitle(request.title().trim());
    demands.setDescription(request.description().trim());

    // Recalcula o prazo conforme a prioridade selecionada
    demands.setDeadline(
        demands.getCreated_at().plusHours(priority.getEnd_date())
    );

    Demands updateDemands = demandsRepository.save(demands);

    return toResponse(updateDemands);
}


    public DemandsResponse updateDate(Integer id) {
        Demands demands = demandsRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhuma demanda foi encontrada"));

        demands.setCompleted_at(OffsetDateTime.now());

        Demands demandsUpdate = demandsRepository.save(demands);

        return toResponse(demandsUpdate);
    }

    public DemandsResponse toResponse(Demands demands) {

        return new DemandsResponse(
            demands.getUsers().getId(),
            demands.getSystem().getId(),
            demands.getPriority().getId(),
            demands.getStatus().getId(),
            demands.getTitle(),
            demands.getDescription(),
            demands.getDeadline(),
            demands.getCompleted_at(),
            demands.getCreated_at()
        );
    }
}
