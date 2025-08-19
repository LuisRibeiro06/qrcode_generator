package com.luisgoncalo.qrcode_generator.dto;

public class QrCodeGenerateResponse {
    private String url;

    public QrCodeGenerateResponse(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

}
