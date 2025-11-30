package com.itech.itech_backend.modules.core.controller;

import com.itech.itech_backend.modules.core.service.UnifiedAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UnifiedAuthService unifiedAuthService;

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUserProfile() {
        try {
            Object profile = unifiedAuthService.getCurrentUserProfile();
            return ResponseEntity.ok(profile);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(
                    Map.of(
                            "success", false,
                            "message", ex.getMessage()
                    )
            );
        }
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateProfile(@RequestBody Map<String, Object> profileData) {
        try {
            Object updated = unifiedAuthService.updateProfile(profileData);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(
                    Map.of(
                            "success", false,
                            "message", ex.getMessage()
                    )
            );
        }
    }
}
