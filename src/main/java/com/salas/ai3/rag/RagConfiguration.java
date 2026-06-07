package com.salas.ai3.rag;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.core.io.Resource;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Configuration
public class RagConfiguration {

    private static final Logger LOG = LoggerFactory.getLogger(RagConfiguration.class);
    private static final String vectorStoreName = "vectorestore.json";

    @Value("classpath:/data/models.json")
    private Resource models;
//
//    @Bean
//    @Lazy
//    SimpleVectorStore simpleVectorStore(ObjectProvider<EmbeddingModel> embeddingModelProvider) throws IOException {
//        EmbeddingModel embeddingModel = embeddingModelProvider.getIfAvailable();
//        if (embeddingModel == null) {
//            throw new IllegalStateException("No EmbeddingModel bean available. Ensure spring-ai-starter-model-google-genai is configured with GOOGLE_GENAI_API_KEY.");
//        }
//        var simpleVectorStore = SimpleVectorStore.builder(embeddingModel).build();
//        var vectorStoreFile = getVectorStoreFile();
//        if (vectorStoreFile.exists()) {
//            LOG.info("Vector Store File Exists,");
//            simpleVectorStore.load(vectorStoreFile);
//        } else {
//            LOG.info("Vector Store File Does Not Exist, loading documents");
//            TextReader textReader = new TextReader(models);
//            textReader.getCustomMetadata().put("filename", "models.txt");
//            List<Document> documents = textReader.get();
//            TextSplitter textSplitter = new TokenTextSplitter();
//            List<Document> splitDocuments = textSplitter.apply(documents);
//            simpleVectorStore.add(splitDocuments);
//            simpleVectorStore.save(vectorStoreFile);
//        }
//        return simpleVectorStore;
//    }

    private File getVectorStoreFile() {
        Path path = Paths.get("src", "main", "resources", "data");
        String absolutePath = path.toFile().getAbsolutePath() + "/" + vectorStoreName;
        return new File(absolutePath);
    }
}
