package com.bowlfullbuddies.bowlfullbuddies.service;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;

class ProductServiceUploadTest {

    @TempDir
    Path tempDirectory;

    @Test
    void storesUploadedImageInConfiguredDirectory() throws Exception {
        ProductService service = new ProductService(null, null, null, null, null);
        Field uploadDirectory = ProductService.class.getDeclaredField("uploadDirectory");
        uploadDirectory.setAccessible(true);
        uploadDirectory.set(service, tempDirectory.toString());

        byte[] contents = new byte[] { 1, 2, 3, 4 };
        String imageUrl = service.storeImage(
                new MockMultipartFile("images", "../carrier.png", "image/png", contents));

        assertTrue(imageUrl.startsWith("/uploads/"));
        String storedName = imageUrl.substring("/uploads/".length());
        assertArrayEquals(contents, Files.readAllBytes(tempDirectory.resolve(storedName)));
    }
}
