package reply.glue.governance.agent.tools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.document.Document;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStoreRetriever;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class providing retrieval tools for the governance agent.
 * This tool allows the AI to fetch relevant documents from the vector store
 * based on a query, with configurable similarity thresholds and result limits.
 */
@Service
@Slf4j
public class RetrievalTool {

    /**
     * Vector store retriever for performing similarity searches.
     * Injected as a read-only view to ensure data integrity.
     * Use bedrockTitanEmbeddingModel bean
     */
    @Autowired
    private VectorStoreRetriever vectorStoreRetriever;

    /**
     * Tool method to retrieve relevant documents from the vector store.
     * This method is exposed as an AI tool that can be called during chat interactions.
     *
     * @param query The search query string to find relevant documents.
     * @param similarityThreshold Minimum similarity score (0.0 to 1.0) for documents to be considered relevant.
     * @param topK Maximum number of documents to return.
     * @param toolContext Context information from the AI chat framework.
     * @return List of relevant documents matching the query criteria.
     */
    @Tool(description = "retrieve relevant documents for a query from the vector store")
    public List<Document> retrieveRelevantDocuments(@ToolParam(description = "query to perform search on)") String query,
                                                    @ToolParam(description = "minimum similarity threshold for retrieved documents") double similarityThreshold,
                                                    @ToolParam(description = "maximum number of documents to return") int topK,
                                                    ToolContext toolContext) {

        log.info("Retrieving relevant documents for query:{} with similarity threshold: {} and topK:{}", query, similarityThreshold, topK);

        // Safety controls to prevent invalid or extreme parameter values
        int safeTopK = Math.min(Math.max(topK, 1), 50); // limit between 1 and 50
        double safeThreshold = Math.min(Math.max(similarityThreshold, 0.0), 1.0); // limit between 0.0 and 1.0

        // Build the search request with sanitized parameters
        SearchRequest request = SearchRequest.builder()
                .similarityThreshold(safeThreshold)
                .topK(safeTopK)
                .query(query)
                .build();

        log.info("Executing similarity search with request: {}", request);
        return vectorStoreRetriever.similaritySearch(request);
    }

}
