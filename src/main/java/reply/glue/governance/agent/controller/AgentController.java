package reply.glue.governance.agent.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import reply.glue.governance.agent.service.IngestionService;
import reply.glue.governance.agent.service.ReasoningService;

import java.util.List;

@Slf4j
@Controller
public class AgentController {

    @Autowired
    ReasoningService reasoningService;
    @Autowired
    IngestionService ingestionService;

    @GetMapping("/")
    public String index() {
        return "index";
    }


    @PostMapping("/chat")
    @ResponseBody
    public String chat(@RequestParam String userId, @RequestBody String query) {

        log.info("Processing Request - UserId:{}, Query:{}", userId, query);
        return reasoningService.process(userId, query);

    }

    @GetMapping("/ingest")
    @ResponseBody
    public List<Document> ingest() {
        return ingestionService.ingestValidationDocuments();
    }

}

