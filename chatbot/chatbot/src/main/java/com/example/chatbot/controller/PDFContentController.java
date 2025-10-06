package com.example.chatbot.controller;

import com.example.chatbot.model.PDFContent;
import com.example.chatbot.service.PDFContentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/pdf")
public class PDFContentController {

    private final PDFContentService pdfContentService;

    public PDFContentController(PDFContentService pdfContentService) {
        this.pdfContentService = pdfContentService;
    }

    @PostMapping("/upload")
    public ResponseEntity<PDFContent> uploadPdf(
            @RequestParam("file") MultipartFile file,
            @RequestParam("createdBy") String createdBy) {
        try {
            PDFContent savedContent = pdfContentService.savePdf(file, createdBy);
            return ResponseEntity.ok(savedContent);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/latest")
    public ResponseEntity<PDFContent> getLatestPdf() {
        PDFContent latestPdf = pdfContentService.getLatestPdf();
        if (latestPdf == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(latestPdf);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PDFContent>> getAllPdfs() {
        List<PDFContent> pdfs = pdfContentService.getAllPdfs();
        if (pdfs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pdfs);
    }
}
