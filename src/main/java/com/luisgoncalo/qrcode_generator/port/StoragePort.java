package com.luisgoncalo.qrcode_generator.port;

public interface StoragePort {

    String uploadFile(byte[] file, String fileName, String contentType);
}
