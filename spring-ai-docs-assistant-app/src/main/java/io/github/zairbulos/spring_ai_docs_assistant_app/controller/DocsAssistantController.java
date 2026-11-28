package io.github.zairbulos.spring_ai_docs_assistant_app.controller;

import io.github.zairbulos.spring_ai_docs_assistant_app.dto.DocsAssistantResponse;
import io.github.zairbulos.spring_ai_docs_assistant_app.service.DocsAssistantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v{version}/chat")
class DocsAssistantController {

    private final DocsAssistantService service;

    DocsAssistantController(DocsAssistantService service) {
        this.service = service;
    }

    @GetMapping
    ResponseEntity<DocsAssistantResponse> chat(@RequestParam String q) {
        return ResponseEntity.ok().body(service.chat(q));
    }

}
