package com.example.demo;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStream;

@RestController
@RequestMapping("/api")
public class CareerCoachController {

    private final ChatClient chatClient;

    public CareerCoachController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/generate-questions")
    public ResponseEntity<String> generateQuestions(
            @RequestParam("resume") MultipartFile resume,
            @RequestParam("jobDescription") String jobDescription) {

        try {
            InputStream inputStream = resume.getInputStream();
            PDDocument document = PDDocument.load(inputStream);
            PDFTextStripper stripper = new PDFTextStripper();
            String resumeText = stripper.getText(document);
            document.close();

            String prompt = "You are a strict technical recruiter. Job description: " + jobDescription +
                    "\nCandidate resume: " + resumeText +
                    "\nGenerate exactly 3 technical interview questions to test the candidate's knowledge gaps. " +
                    "Return ONLY a raw JSON array of 3 strings. No markdown, no intro text.";

            String response = chatClient.prompt(prompt).call().content();
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // THIS WILL FINALLY REVEAL THE REAL ERROR IN YOUR CONSOLE
            System.out.println("====== REAL ERROR START ======");
            e.printStackTrace();
            System.out.println("====== REAL ERROR END ======");
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}

