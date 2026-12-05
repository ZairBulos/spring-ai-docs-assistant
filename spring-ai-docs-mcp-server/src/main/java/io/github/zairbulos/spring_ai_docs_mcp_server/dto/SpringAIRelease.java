package io.github.zairbulos.spring_ai_docs_mcp_server.dto;

public record SpringAIRelease(
        String version,
        String apiDocUrl,
        String referenceDocUrl,
        String status,
        boolean current
) {

    public SpringAIRelease {
        if (referenceDocUrl != null && version != null) {
            referenceDocUrl = referenceDocUrl.replace("{version}", version);
        }
    }

}
