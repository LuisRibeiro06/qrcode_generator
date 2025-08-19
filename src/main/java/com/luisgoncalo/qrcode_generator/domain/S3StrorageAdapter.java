package com.luisgoncalo.qrcode_generator.domain;

import com.luisgoncalo.qrcode_generator.port.StoragePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Component
public class S3StrorageAdapter implements StoragePort {

    private final S3Client s3Client;

    private final String bucketName;

    private final String region;

    public S3StrorageAdapter(@Value("${aws.s3.bucket-name}") String bucketName, @Value("${aws.region}") String region) {
        this.s3Client = S3Client.builder().region(Region.of(region)).build();
        this.bucketName = bucketName;
        this.region = region;
    }

    @Override
    public String uploadFile(byte[] file, String fileName, String contentType) {
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(fileName)
                .contentType(contentType)
                .build();

        s3Client.putObject(request, RequestBody.fromBytes(file));

        return String.format("https://s3-%s.amazonaws.com/%s/%s", region, bucketName, fileName);
    }

}
