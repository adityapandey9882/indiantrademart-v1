package com.itech.itech_backend.modules.core.controller;

import com.itech.itech_backend.modules.core.repository.LocationRepository;
import com.itech.itech_backend.modules.core.service.LocationDataInitializer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Public API controller for location data (states and cities)
 * Used by frontend registration forms and other public pages
 */
@RestController
@RequestMapping("/api/public/locations")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:3000")
public class PublicLocationController {

    private final LocationRepository locationRepository;
    private final LocationDataInitializer locationDataInitializer;

    /**
     * Get all distinct active states
     * Public endpoint - no authentication required
     */
    @GetMapping("/states")
    public ResponseEntity<?> getStates() {
        try {
            List<String> states = locationRepository.findDistinctActiveStates();
            return ResponseEntity.ok(Map.of(
                "success", true,
                "states", states,
                "count", states.size()
            ));
        } catch (Exception e) {
            log.error("Error fetching states: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(Map.of("success", false, "error", "Failed to fetch states"));
        }
    }

    /**
     * Get all distinct active cities for a given state (by state parameter)
     * Public endpoint - no authentication required
     */
    @GetMapping("/cities")
    public ResponseEntity<?> getCitiesByState(@RequestParam String state) {
        try {
            List<String> cities = locationRepository.findDistinctActiveCitiesByState(state);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "state", state,
                "cities", cities,
                "count", cities.size()
            ));
        } catch (Exception e) {
            log.error("Error fetching cities for state {}: {}", state, e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(Map.of("success", false, "error", "Failed to fetch cities"));
        }
    }

    /**
     * Get all distinct active cities for a given state ID
     * Public endpoint - no authentication required
     */
    @GetMapping("/states/{stateId}/cities")
    public ResponseEntity<?> getCitiesByStateId(@PathVariable Long stateId) {
        try {
            // Get all states and map ID to name
            List<String> states = locationRepository.findDistinctActiveStates();
            String stateName = null;
            
            // Map state ID (1-based index) to state name
            if (stateId > 0 && stateId <= states.size()) {
                stateName = states.get(stateId.intValue() - 1);
                log.info("Mapped state ID {} to state name: {}", stateId, stateName);
            } else {
                log.warn("Invalid state ID: {}", stateId);
                return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", "Invalid state ID"));
            }
            
            // Fetch cities for the mapped state name
            List<String> cities = locationRepository.findDistinctActiveCitiesByState(stateName);
            log.info("Found {} cities for state: {}", cities.size(), stateName);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "stateId", stateId,
                "stateName", stateName,
                "cities", cities,
                "count", cities.size()
            ));
        } catch (Exception e) {
            log.error("Error fetching cities for state ID {}: {}", stateId, e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(Map.of("success", false, "error", "Failed to fetch cities"));
        }
    }

    /**
     * Seed Indian locations (development endpoint)
     * This populates the database with all Indian states and cities
     */
    @PostMapping("/seed")
    public ResponseEntity<?> seedLocations() {
        try {
            log.info("🌱 Seeding Indian locations");
            locationDataInitializer.seedIndianLocations();
            
            Map<String, String> response = Map.of(
                "status", "success",
                "message", "Indian locations seeded successfully",
                "timestamp", String.valueOf(System.currentTimeMillis())
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("❌ Error seeding locations: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(Map.of(
                    "status", "error",
                    "message", "Seeding failed: " + e.getMessage()
                ));
        }
    }
}
