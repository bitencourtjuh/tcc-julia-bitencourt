package com.client.ocr_client.entity;

import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "document_files")
public class DocumentFile {

    @Id
    private UUID processamentoId;

    @Column(name = "documento_id", unique = true)
    private Long documentoId;

    @Column(name = "nome_arquivo", nullable = false)
    private String nomeArquivo;

    @Column(name = "mime_type", nullable = false)
    private String mimeType;

    @JdbcTypeCode(SqlTypes.LONG32VARBINARY)
    @Column(name = "conteudo", nullable = false)
    private byte[] conteudo;

    protected DocumentFile() {
    }

    public DocumentFile(
            UUID processamentoId,
            String nomeArquivo,
            String mimeType,
            byte[] conteudo
    ) {
        this.processamentoId = processamentoId;
        this.nomeArquivo = nomeArquivo;
        this.mimeType = mimeType;
        this.conteudo = conteudo.clone();
    }

    public UUID getProcessamentoId() {
        return processamentoId;
    }

    public Long getDocumentoId() {
        return documentoId;
    }

    public void setDocumentoId(Long documentoId) {
        this.documentoId = documentoId;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public String getMimeType() {
        return mimeType;
    }

    public byte[] getConteudo() {
        return conteudo.clone();
    }
}
