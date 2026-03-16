package reply.glue.governance.agent.config;

import org.springframework.ai.bedrock.converse.BedrockChatOptions;
import org.springframework.ai.bedrock.converse.BedrockProxyChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import reply.glue.governance.agent.tools.RetrievalTool;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ChatClientConfig {

    @Value("${spring.ai.bedrock.reasoning-model}")
    private String model;

    @Value("classpath:/prompts/system-prompt.md")
    private Resource systemPrompt;

    @Bean("bedrockClient")
    ChatClient bedrockClient(BedrockProxyChatModel bedrockProxyChatModel, RetrievalTool retrievalTool) {

        BedrockChatOptions bedrockChatOptions = BedrockChatOptions.builder().model(model).build();

        List<ToolCallback> tools = new ArrayList<>(List.of(ToolCallbacks.from(retrievalTool)));

        return ChatClient.builder(bedrockProxyChatModel)
                .defaultOptions(bedrockChatOptions)
                .defaultSystem(systemPrompt)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultToolCallbacks(tools)
                .build();
    }

}
