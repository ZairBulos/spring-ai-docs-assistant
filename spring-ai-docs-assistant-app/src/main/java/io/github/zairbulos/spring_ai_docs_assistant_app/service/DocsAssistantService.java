package io.github.zairbulos.spring_ai_docs_assistant_app.service;

import io.github.zairbulos.spring_ai_docs_assistant_app.dto.DocsAssistantResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class DocsAssistantService {

    private static final int TOP_K = 4;
    private static final double SIMILARITY_THRESHOLD = 0.6;

    private final ChatClient chatClient;
    private final QuestionAnswerAdvisor ragAdvisor;

    public DocsAssistantService(
            ChatClient chatClient,
            VectorStore vectorStore,
            @Value("classpath:/prompts/rag-prompt.st") Resource ragPrompt
    ) {
        this.chatClient = chatClient;
        this.ragAdvisor = QuestionAnswerAdvisor
                .builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .topK(TOP_K)
                        .similarityThreshold(SIMILARITY_THRESHOLD)
                        .build())
                .promptTemplate(PromptTemplate.builder()
                        .resource(ragPrompt)
                        .build())
                .build();
    }

    public DocsAssistantResponse chat(final String question, final String conversationId) {
        return chatClient
                .prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .advisors(ragAdvisor)
                .call()
                .entity(DocsAssistantResponse.class);
    }

}
