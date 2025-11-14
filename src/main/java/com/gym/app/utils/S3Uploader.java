package com.gym.app.utils;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class S3Uploader {
    private static final String CONTENT_TYPE = "text/csv";

    public void uploadAllFiles(String bucketName, String prefix, String s3Prefix, Path folderPath) throws IOException {
        Region region = Region.EU_NORTH_1;

        S3Client s3Client = S3Client.builder()
                .region(region)
                .build();

        try (Stream<Path> files = Files.walk(folderPath)) {
            files.filter(path -> Files.isRegularFile(path) && path.toString().endsWith(prefix))
                .forEach(file -> {
                    String key = s3Prefix + folderPath.relativize(file).toString().replace("\\", "/");

                    try {
                        s3Client.putObject(
                                PutObjectRequest.builder()
                                        .bucket(bucketName)
                                        .key(key)
                                        .contentType(CONTENT_TYPE)
                                        .build(),
                                RequestBody.fromFile(file)
                        );
                    } catch (Exception e) {
                        Logger.getAnonymousLogger(e.getMessage());
                    }
                });
        }
    }
}
