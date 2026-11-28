package io.github.zairbulos.spring_ai_docs_assistant_app.config;

import org.springframework.ai.chat.client.AdvisorParams;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class DocsAssistantConfiguration {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder,
            @Value("classpath:/prompts/system-prompt.st") Resource systemPrompt
    ) {
        return builder
                .defaultSystem(systemPrompt)
                .defaultAdvisors(AdvisorParams.ENABLE_NATIVE_STRUCTURED_OUTPUT)
                .build();
    }

}
