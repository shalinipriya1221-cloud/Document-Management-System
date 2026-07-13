package docsign.demo.service;

import docsign.demo.entity.Document;
import docsign.demo.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public Document saveDocument(Document document) {
        return documentRepository.save(document);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Document getDocumentById(Long id) {
        return documentRepository.findById(id).orElse(null);
    }

    public Document updateDocument(Long id, Document document) {

        Document existingDocument = documentRepository.findById(id).orElse(null);

        if (existingDocument != null) {
            existingDocument.setTitle(document.getTitle());
            existingDocument.setFileName(document.getFileName());
            existingDocument.setFilePath(document.getFilePath());

            return documentRepository.save(existingDocument);
        }

        return null;
    }

    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }
}