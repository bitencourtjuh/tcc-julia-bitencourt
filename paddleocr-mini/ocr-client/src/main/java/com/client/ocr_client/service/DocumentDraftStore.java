package com.client.ocr_client.service;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.client.ocr_client.entity.DocumentDraft;
import com.client.ocr_client.entity.DocumentFile;
import com.client.ocr_client.repository.DocumentDraftRepository;
import com.client.ocr_client.repository.DocumentFileRepository;

@Service
public class DocumentDraftStore {

    private final DocumentFileRepository documentFileRepository;

    private final DocumentDraftRepository repository;

    public DocumentDraftStore(
            DocumentDraftRepository repository,
            DocumentFileRepository documentFileRepository
    ) {
        this.repository = repository;
        this.documentFileRepository = documentFileRepository;
    }

    @Transactional
    public UUID create(
            String nomeArquivo,
            String textoExtraido,
            String mimeType,
            byte[] conteudo
    ) {
        UUID id = UUID.randomUUID();

        DocumentDraft draft = new DocumentDraft(
                id,
                nomeArquivo,
                textoExtraido
        );

        DocumentFile arquivo = new DocumentFile(
                id,
                nomeArquivo,
                mimeType,
                conteudo
        );

        repository.save(draft);
        documentFileRepository.save(arquivo);

        return id;
    }

    public DocumentDraft findForConfirmation(UUID id) {
        return repository.findForConfirmation(id)
                .orElseThrow(()
                        -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Processamento OCR não encontrado."
                        )
                );
    }
}
