package com.luisgoncalo.qrcode_generator.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.luisgoncalo.qrcode_generator.dto.QrCodeGenerateRequest;
import com.luisgoncalo.qrcode_generator.dto.QrCodeGenerateResponse;
import com.luisgoncalo.qrcode_generator.exception.QrCodeGenerationException;
import com.luisgoncalo.qrcode_generator.port.StoragePort;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;

@Service
public class QrCodeGeneratorService {

    private final StoragePort storagePort;


    public QrCodeGeneratorService(StoragePort storagePort) {
        this.storagePort = storagePort;
    }

    public QrCodeGenerateResponse generateQrCode(QrCodeGenerateRequest request) {
        String text = request.getText();

        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 200, 200);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix,"png",stream);
            byte[] pngQrCodeData = stream.toByteArray();

            String qrCodeUrl = storagePort.uploadFile(pngQrCodeData, UUID.randomUUID().toString(), "image/png");
            stream.close();
            return new QrCodeGenerateResponse(qrCodeUrl);
        } catch (WriterException e) {
            throw new QrCodeGenerationException(e.getMessage());
    }catch (IOException e) {
        throw new QrCodeGenerationException(e.getMessage());}
    }
}
