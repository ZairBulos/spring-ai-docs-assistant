package io.github.zairbulos.spring_ai_docs_assistant_app.service;

import io.github.zairbulos.spring_ai_docs_assistant_app.dto.DocsAssistantResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class DocsAssistantService {

    private final ChatClient chatClient;

    public DocsAssistantService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public DocsAssistantResponse chat(String question) {
        return chatClient
                .prompt()
                .user(u -> u
                        .text("Answer the following question with a short, well-structured explanation: {question}")
                        .param("question", question)
                )
                .call()
                .entity(DocsAssistantResponse.class);
    }

}
