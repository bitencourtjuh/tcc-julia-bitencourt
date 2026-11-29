package com.client.ocr_client.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.client.ocr_client.entity.DocumentFile;

public interface DocumentFileRepository
        extends JpaRepository<DocumentFile, UUID> {

    Optional<DocumentFile> findByDocumentoId(
            Long documentoId
    );
}
