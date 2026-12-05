package io.github.zairbulos.spring_ai_docs_mcp_server.client;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.zairbulos.spring_ai_docs_mcp_server.dto.SpringAIRelease;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class SpringAIReleasesClient {

    private final RestClient restClient;

    public SpringAIReleasesClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://api.spring.io/projects/spring-ai/releases")
                .build();
    }

    public List<SpringAIRelease> fetchReleases() {
        return restClient
                .get()
                .retrieve()
                .body(ReleasesResponse.class)
                .embedded()
                .releases();
    }

    private record ReleasesResponse(@JsonProperty("_embedded") Embedded embedded) {
        record Embedded(List<SpringAIRelease> releases) {}
    }

}
