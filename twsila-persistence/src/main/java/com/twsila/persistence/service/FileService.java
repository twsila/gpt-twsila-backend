package com.twsila.persistence.service;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.twsila.common.config.AwsS3Config;
import com.twsila.common.constant.TwsilaConstants;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralFileException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {
    private final AwsS3Config awsS3Config;

    public ResponseEntity<String> uploadFiles(List<MultipartFile> files, String fullUserId) {
        if (files != null && !files.isEmpty()) {
            List<String> uploadedFileNames = new ArrayList<>();
            try {
                for (MultipartFile file : files) {
                    if (Objects.requireNonNull(file.getOriginalFilename()).isEmpty()) {
                        throw new GeneralFileException(TwsilaErrorCodes.FILE_NOT_EXIST);
                    }
                    String fileName = fullUserId + TwsilaConstants.SLASH + Objects.requireNonNull(file.getOriginalFilename());
                    ObjectMetadata metadata = new ObjectMetadata();
                    metadata.setContentType(file.getContentType());
                    metadata.setContentLength(file.getSize());

                    awsS3Config.s3Client().putObject(new PutObjectRequest(awsS3Config.getBucketName(), fileName, file.getInputStream(), metadata));
                    uploadedFileNames.add(fileName);
                }
                return ResponseEntity.ok("Files uploaded successfully!");

            } catch (IOException e) {
                for (String fileName : uploadedFileNames) {
                    deleteFile(fileName);
                }
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload files.");
            }
        }
        return null;
    }

    public void deleteFile(String fileName) {
        try {
            if (!awsS3Config.s3Client().doesObjectExist(awsS3Config.getBucketName(), fileName)) {
                throw new RuntimeException("File not found: " + fileName);
            }
            awsS3Config.s3Client().deleteObject(awsS3Config.getBucketName(), fileName);
            log.info("File {} deleted successfully", fileName);
        } catch (AmazonServiceException e) {
            log.error("Error deleting file from S3", e);
            throw new RuntimeException("Failed to delete file from S3", e);
        }
    }

    public String generateFileUrl(String fullUserId, String fileName) {
        return (new StringBuilder())
                .append(awsS3Config.getS3BaseUrl())
                .append(TwsilaConstants.SLASH)
                .append(fullUserId)
                .append(TwsilaConstants.SLASH)
                .append(fileName)
                .toString();
    }
}

