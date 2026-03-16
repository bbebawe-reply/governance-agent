package reply.glue.governance.agent.config;

import org.springframework.ai.bedrock.titan.BedrockTitanEmbeddingModel;
import org.springframework.ai.bedrock.titan.api.TitanEmbeddingBedrockApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.regions.Region;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

@Configuration
public class EmbeddingModelConfig {

    @Bean
    @Primary
    public BedrockTitanEmbeddingModel bedrockTitanEmbeddingModel() {
        TitanEmbeddingBedrockApi titanEmbeddingBedrockApi = new TitanEmbeddingBedrockApi(TitanEmbeddingBedrockApi.TitanEmbeddingModel.TITAN_EMBED_TEXT_V2.id(), Region.EU_WEST_2.id(), Duration.of(2, ChronoUnit.MINUTES));
        return new BedrockTitanEmbeddingModel(titanEmbeddingBedrockApi, null);
    }

}
