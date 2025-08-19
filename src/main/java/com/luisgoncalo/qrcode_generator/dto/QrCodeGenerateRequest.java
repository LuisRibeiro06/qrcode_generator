package com.luisgoncalo.qrcode_generator.dto;

public class QrCodeGenerateRequest {
    private String text;

    public QrCodeGenerateRequest(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

}
