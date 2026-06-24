package documentservice.controller;

import java.io.IOException;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import documentservice.Entity.Document;
import documentservice.Entity.DocumentType;
import documentservice.service.DocumentService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping("/upload")
    public ResponseEntity<Document> upload(
            @RequestParam Long claimId,
            @RequestParam DocumentType documentType,
            @RequestParam MultipartFile file
    ) throws IOException {

        return ResponseEntity.ok(
                documentService.uploadDocument(
                        claimId,
                        documentType,
                        file
                )
        );
    }

  
}