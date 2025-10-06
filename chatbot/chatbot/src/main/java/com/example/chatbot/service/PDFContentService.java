package com.example.chatbot.service;

import com.example.chatbot.model.PDFContent;
import com.example.chatbot.repository.PDFContentRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PDFContentService {

    private final PDFContentRepository pdfContentRepository;

    public PDFContentService(PDFContentRepository pdfContentRepository) {
        this.pdfContentRepository = pdfContentRepository;
    }

    public PDFContent savePdf(MultipartFile file, String createdBy) throws IOException {
        String extractedText;
        String title;

        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            // ✅ Extract text
            PDFTextStripper stripper = new PDFTextStripper();
            extractedText = stripper.getText(document);

            // ✅ Try to get title from PDF metadata
            PDDocumentInformation info = document.getDocumentInformation();
            title = (info != null && info.getTitle() != null && !info.getTitle().isBlank())
                    ? info.getTitle()
                    : file.getOriginalFilename(); // fallback to uploaded filename
        }

        // ✅ Save to database
        PDFContent pdfContent = new PDFContent();
        pdfContent.setTitle(title);
        pdfContent.setContent(extractedText);
        pdfContent.setCreatedBy(createdBy);
        pdfContent.setCreatedAt(LocalDateTime.now());
        pdfContent.setUpdatedAt(LocalDateTime.now());

        return pdfContentRepository.save(pdfContent);
    }

    public PDFContent getLatestPdf() {
        return pdfContentRepository
                .findTopByOrderByCreatedAtDesc()
                .orElse(null);
    }

    public List<PDFContent> getAllPdfs() {
        return pdfContentRepository.findAllByOrderByCreatedAtDesc();
    }

    public String extractTextFromPdf(MultipartFile file) throws IOException {
        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }
}
