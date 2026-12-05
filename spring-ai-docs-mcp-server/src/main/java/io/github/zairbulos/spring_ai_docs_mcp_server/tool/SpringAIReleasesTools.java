package io.github.zairbulos.spring_ai_docs_mcp_server.tool;

import io.github.zairbulos.spring_ai_docs_mcp_server.client.SpringAIReleasesClient;
import io.github.zairbulos.spring_ai_docs_mcp_server.dto.SpringAIRelease;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SpringAIReleasesTools {

    private final SpringAIReleasesClient releasesClient;

    public SpringAIReleasesTools(SpringAIReleasesClient releasesClient) {
        this.releasesClient = releasesClient;
    }

    @McpTool(
            name = "get_spring_ai_releases",
            description = """
                    Get all releases for the Spring AI project,
                    including version, status, documentation URLs and whether it is the current release.
                    """
    )
    public List<SpringAIRelease> getReleases() {
        return releasesClient.fetchReleases();
    }

}
