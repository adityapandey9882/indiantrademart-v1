package com.itech.itech_backend.modules.product.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Service
@Slf4j
public class FileStorageService {

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    @Value("${app.upload.max-file-size:10485760}") // 10MB default
    private long maxFileSize;

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(
        "jpg", "jpeg", "png", "gif", "webp", "bmp", "svg"
    );

    private static final Set<String> ALLOWED_MIME_TYPES = Set.of(
        "image/jpeg", "image/png", "image/gif", "image/webp", "image/bmp", "image/svg+xml"
    );

    /**
     * Store product image file and return the relative path
     */
    public String storeProductImage(MultipartFile file, Long vendorId, Long productId) throws IOException {
        validateFile(file);

        String fileName = generateFileName(vendorId, productId, file.getOriginalFilename());
        String filePath = String.format("products/%d/%d/", vendorId, productId);
        Path uploadPath = Paths.get(uploadDir, filePath);

        // Create directories if they don't exist
        Files.createDirectories(uploadPath);

        // Save file
        Path fileLocation = uploadPath.resolve(fileName);
        Files.write(fileLocation, file.getBytes());

        log.info("✅ File stored successfully: {}", fileLocation);

        // Return relative path for database storage
        return filePath + fileName;
    }

    /**
     * Store multiple product images
     */
    public List<String> storeProductImages(List<MultipartFile> files, Long vendorId, Long productId) throws IOException {
        List<String> storedPaths = new ArrayList<>();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String path = storeProductImage(file, vendorId, productId);
                storedPaths.add(path);
            }
        }

        return storedPaths;
    }

    /**
     * Delete product image file
     */
    public void deleteProductImage(String relativePath) throws IOException {
        Path fileLocation = Paths.get(uploadDir, relativePath);

        if (Files.exists(fileLocation)) {
            Files.delete(fileLocation);
            log.info("✅ File deleted successfully: {}", fileLocation);
        } else {
            log.warn("⚠️ File not found for deletion: {}", fileLocation);
        }
    }

    /**
     * Delete all images for a product
     */
    public void deleteProductImages(Long vendorId, Long productId) throws IOException {
        String dirPath = String.format("products/%d/%d/", vendorId, productId);
        Path directory = Paths.get(uploadDir, dirPath);

        if (Files.exists(directory)) {
            Files.list(directory)
                .forEach(filePath -> {
                    try {
                        Files.delete(filePath);
                    } catch (IOException e) {
                        log.error("❌ Error deleting file: {}", filePath, e);
                    }
                });

            // Delete the directory if empty
            try {
                Files.delete(directory);
                log.info("✅ Directory deleted: {}", directory);
            } catch (IOException e) {
                log.warn("⚠️ Could not delete empty directory: {}", directory);
            }
        }
    }

    /**
     * Get file bytes for serving
     */
    public byte[] getFileBytes(String relativePath) throws IOException {
        Path fileLocation = Paths.get(uploadDir, relativePath);

        if (!Files.exists(fileLocation)) {
            throw new IOException("File not found: " + relativePath);
        }

        return Files.readAllBytes(fileLocation);
    }

    /**
     * Get MIME type of file
     */
    public String getFileMimeType(String fileName) {
        try {
            return Files.probeContentType(Paths.get(fileName));
        } catch (IOException e) {
            return "application/octet-stream";
        }
    }

    /**
     * Validate file before storage
     */
    private void validateFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("File is empty");
        }

        if (file.getSize() > maxFileSize) {
            throw new IOException("File size exceeds maximum allowed size of " + (maxFileSize / 1024 / 1024) + "MB");
        }

        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null || originalFileName.isEmpty()) {
            throw new IOException("Invalid file name");
        }

        String fileExtension = getFileExtension(originalFileName).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(fileExtension)) {
            throw new IOException("File type not allowed. Allowed types: " + String.join(", ", ALLOWED_EXTENSIONS));
        }

        String mimeType = file.getContentType();
        if (mimeType == null || !ALLOWED_MIME_TYPES.contains(mimeType)) {
            throw new IOException("Invalid MIME type: " + mimeType);
        }
    }

    /**
     * Generate unique file name
     */
    private String generateFileName(Long vendorId, Long productId, String originalFileName) {
        String fileExtension = getFileExtension(originalFileName);
        String timeStamp = String.valueOf(System.currentTimeMillis());
        return String.format("product_%d_%s.%s", productId, timeStamp, fileExtension);
    }

    /**
     * Extract file extension
     */
    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }

    /**
     * Check if file exists
     */
    public boolean fileExists(String relativePath) {
        return Files.exists(Paths.get(uploadDir, relativePath));
    }

    /**
     * Get file size
     */
    public long getFileSize(String relativePath) throws IOException {
        Path fileLocation = Paths.get(uploadDir, relativePath);
        if (Files.exists(fileLocation)) {
            return Files.size(fileLocation);
        }
        return 0;
    }

    /**
     * Create upload directory if not exists
     */
    public void ensureUploadDirExists() throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
            log.info("✅ Upload directory created: {}", uploadPath);
        }
    }
}
