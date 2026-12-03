package io.github.zairbulos.spring_ai_docs_assistant_app.controller;

import io.github.zairbulos.spring_ai_docs_assistant_app.dto.DocsAssistantResponse;
import io.github.zairbulos.spring_ai_docs_assistant_app.service.DocsAssistantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v{version}/chat")
class DocsAssistantController {

    private static final String CONVERSATION_ID_HEADER = "X-Conversation-Id";

    private final DocsAssistantService service;

    DocsAssistantController(DocsAssistantService service) {
        this.service = service;
    }

    @GetMapping
    ResponseEntity<DocsAssistantResponse> chat(
            @RequestParam String q,
            @RequestHeader(value = CONVERSATION_ID_HEADER, required = false) String conversationId
    ) {
        var id = (conversationId != null) ? conversationId : UUID.randomUUID().toString();

        return ResponseEntity.ok()
                .header(CONVERSATION_ID_HEADER, id)
                .body(service.chat(q, id));
    }

}
