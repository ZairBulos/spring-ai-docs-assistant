package io.github.zairbulos.spring_ai_docs_assistant_app.ingestion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
class KnowledgeBaseIndexer {

    private static final Logger log = LoggerFactory.getLogger(KnowledgeBaseIndexer.class);

    private static final String ROOT = "knowledge-base/";

    private final VectorStore vectorStore;
    private final Resource[] knowledgeFiles;

    KnowledgeBaseIndexer(
            VectorStore vectorStore,
            @Value("classpath*:knowledge-base/**/*.adoc") Resource[] knowledgeFiles
    ) {
        this.vectorStore = vectorStore;
        this.knowledgeFiles = knowledgeFiles;
    }

    @EventListener(ApplicationReadyEvent.class)
    void index() {
        log.info("Starting knowledge base indexing...");

        if (knowledgeFiles.length == 0) {
            log.warn("Knowledge base indexing skipped: no resources found.");
            return;
        }

        // Extract
        List<Document> documents = Arrays.stream(knowledgeFiles)
                .flatMap(resource -> read(resource).stream())
                .toList();

        // Transform
        var splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .withMinChunkLengthToEmbed(25)
                .build();
        var chunks = splitter.apply(documents);

        // Load
        vectorStore.add(chunks);

        log.info("Knowledge base indexing completed successfully. Documents: {}, Chunks: {}", documents.size(), chunks.size());
    }

    private List<Document> read(Resource resource) {
        var path = relativePath(resource);
        var category = path.substring(0, Math.max(path.indexOf('/'), 0) == 0 ? path.length() : path.indexOf('/'));

        var reader = new TextReader(resource);
        reader.getCustomMetadata().put("path", path);
        reader.getCustomMetadata().put("category", category);

        return reader.get();
    }

    private String relativePath(Resource resource) {
        try {
            String url = resource.getURL().toString();
            int index = url.lastIndexOf(ROOT);
            return index >= 0 ? url.substring(index + ROOT.length()) : String.valueOf(resource.getFilename());
        } catch (IOException e) {
            return String.valueOf(resource.getFilename());
        }
    }

}
