package winkas.system_hub.feedback;

import java.util.List;

import org.springframework.stereotype.Service;

import winkas.system_hub.exceptions.ResourceNotFoundException;
import winkas.system_hub.feedback.dto.FeedbackRequest;
import winkas.system_hub.feedback.dto.FeedbackResponse;
import winkas.system_hub.system.SystemRepository;
import winkas.system_hub.system.Systems;

@Service
public class FeedbackService {
    
    private final FeedbackRepository feedbackRepository;

    private final SystemRepository systemRepository;

    public FeedbackService(FeedbackRepository feedbackRepository, SystemRepository systemRepository) {
        this.feedbackRepository = feedbackRepository;
        this.systemRepository = systemRepository;
    }

    public List<FeedbackResponse> findAll() {
        return feedbackRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public FeedbackResponse findById(Integer id) {
        Feedback feedback =  feedbackRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Nenhum Feedback encontrado"));

        return toResponse(feedback);
    }

    public FeedbackResponse create(FeedbackRequest request) {

        Systems system = systemRepository.findById(request.id_system())
            .orElseThrow(() -> new ResourceNotFoundException("Sistema não encontrado"));

        Feedback feedback = new Feedback();

        feedback.setSystem(system);
        feedback.setScore(request.score());
        feedback.setName(clean(request.name()));
        feedback.setEmail(clean(request.email()));
        feedback.setDescription(clean(request.description()));

        Feedback saved = feedbackRepository.save(feedback);

        return toResponse(saved);
}

    private String clean(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private FeedbackResponse toResponse(Feedback feedback) {

        return new FeedbackResponse(
            feedback.getSystem().getId(),
            feedback.getScore(),
            feedback.getName(),
            feedback.getEmail(),
            feedback.getDescription(),
            feedback.getCreated_at()
        );
    }
}