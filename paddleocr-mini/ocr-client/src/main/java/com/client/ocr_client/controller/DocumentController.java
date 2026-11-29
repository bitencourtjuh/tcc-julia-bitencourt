package com.client.ocr_client.controller;

import java.nio.charset.StandardCharsets;

import org.springframework.http.CacheControl;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.client.ocr_client.dto.Invoice;
import com.client.ocr_client.entity.DocumentFile;
import com.client.ocr_client.service.DocumentService;
import com.client.ocr_client.service.OcrService;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final OcrService ocrService;
    private final DocumentService documentService;

    public DocumentController(OcrService ocrService, DocumentService documentService) {
        this.ocrService = ocrService;
        this.documentService = documentService;
    }

    @PostMapping("/ocr")
    public Invoice uploadDocument(
            @RequestParam("file") MultipartFile file) throws Exception {

        return ocrService.processDocument(file);
    }

    @GetMapping("/{id}/arquivo")
    public ResponseEntity<byte[]> obterArquivo(
            @PathVariable("id") Long id
    ) {
        DocumentFile arquivo = documentService
                .obterArquivo(id);

        byte[] bytes = arquivo.getConteudo();

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .contentType(MediaType.parseMediaType(
                        arquivo.getMimeType()
                ))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.inline()
                                .filename(
                                        arquivo.getNomeArquivo(),
                                        StandardCharsets.UTF_8
                                )
                                .build()
                                .toString()
                )
                .header(
                        "X-Content-Type-Options",
                        "nosniff"
                )
                .contentLength(bytes.length)
                .body(bytes);
    }

}
