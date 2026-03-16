package reply.glue.governance.agent.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.DocumentWriter;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class IngestionService {

    @Autowired
    DocumentWriter documentWriter;

    @Value("classpath:/data/jobApplication.json")
    private Resource resource;


    public List<Document> ingestValidationDocuments() {
        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(this.resource);
        List<Document> documents = tikaDocumentReader.read();


        documentWriter.write(documents);

        return documents;
    }


}
