package documentservice.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import documentservice.Entity.Document;
import documentservice.Entity.DocumentType;
import documentservice.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final CloudinaryService cloudinaryService;

    public Document uploadDocument(Long claimId,DocumentType documentType,
                                   MultipartFile file) throws IOException {

        // upload file to cloudinary
        Map uploadResult = cloudinaryService.uploadFile(file);

        // create document entity
        Document document = Document.builder()
                .claimId(claimId)
                .documentType(documentType)
                .fileName(file.getOriginalFilename())
                .cloudinaryUrl(uploadResult.get("secure_url").toString())
                .publicId(uploadResult.get("public_id").toString())
                .uploadedAt(LocalDateTime.now())
                .build();

        // save to DB
        return documentRepository.save(document);
    }
}