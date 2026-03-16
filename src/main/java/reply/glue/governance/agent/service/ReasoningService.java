package reply.glue.governance.agent.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class ReasoningService {

    @Autowired
    @Qualifier("bedrockClient")
    private ChatClient bedrockClient;


    public String process(String userId, String query) {
        return bedrockClient.prompt()
                .user(query).toolContext(Map.of("userId", userId)).call().content();
    }

}
