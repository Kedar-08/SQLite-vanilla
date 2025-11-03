package com.example.backend.web;

import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.backend.web.dto.UploadResponse;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    @PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UploadResponse> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "filename", required = false) String filename,
            @RequestParam(value = "mimeType", required = false) String mimeType,
            @RequestParam(value = "timestamp", required = false) Long timestamp,
            @RequestParam(value = "latitude", required = false) String latitude,
            @RequestParam(value = "longitude", required = false) String longitude
    ) throws Exception {
        // In a real app: persist the file somewhere (S3, disk, DB) and record metadata
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        String serverId = UUID.randomUUID().toString();
        UploadResponse resp = new UploadResponse(serverId, "ok");
        return ResponseEntity.ok(resp);
    }
}


