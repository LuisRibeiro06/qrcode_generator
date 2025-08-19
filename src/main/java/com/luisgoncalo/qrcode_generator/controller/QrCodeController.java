package com.luisgoncalo.qrcode_generator.controller;

import com.luisgoncalo.qrcode_generator.dto.QrCodeGenerateRequest;
import com.luisgoncalo.qrcode_generator.dto.QrCodeGenerateResponse;
import com.luisgoncalo.qrcode_generator.exception.QrCodeGenerationException;
import com.luisgoncalo.qrcode_generator.service.QrCodeGeneratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/qrcode")
public class QrCodeController {

    private final QrCodeGeneratorService qrCodeGeneratorService;

    public QrCodeController(QrCodeGeneratorService qrCodeGeneratorService) {
        this.qrCodeGeneratorService = qrCodeGeneratorService;
    }

    @PostMapping
    public ResponseEntity<QrCodeGenerateResponse> generateQrCode(@RequestBody QrCodeGenerateRequest request) {
        try {
            QrCodeGenerateResponse response = qrCodeGeneratorService.generateQrCode(request);
            return ResponseEntity.ok(response);
        }catch (QrCodeGenerationException e){
            return ResponseEntity.badRequest().build();
        }
    }
}
