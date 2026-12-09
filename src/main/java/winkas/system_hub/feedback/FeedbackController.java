package winkas.system_hub.feedback;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import winkas.system_hub.feedback.dto.FeedbackRequest;
import winkas.system_hub.feedback.dto.FeedbackResponse;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    
    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping
    public List<FeedbackResponse> findAll(){
        return feedbackService.findAll();
    }

    @GetMapping("/{id}")
    public FeedbackResponse findById(@PathVariable Integer id){
        return feedbackService.findById(id);
    }

    @PostMapping
    public FeedbackResponse create(@Valid @RequestBody FeedbackRequest request) {
        return feedbackService.create(request);
    }
}
