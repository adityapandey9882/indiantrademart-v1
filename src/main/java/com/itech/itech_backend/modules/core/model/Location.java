package com.itech.itech_backend.modules.core.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "locations", indexes = {
    @Index(name = "idx_location_country", columnList = "country"),
    @Index(name = "idx_location_state", columnList = "state"),
    @Index(name = "idx_location_city", columnList = "city"),
    @Index(name = "idx_location_pincode", columnList = "pincode")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Legacy column from the original Flyway V1 schema.
     *
     * Still marked as NOT NULL in the database, so we must always provide a
     * value when inserting a new row. We treat this as a human‑readable label
     * for the location (usually "City, State").
     */
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    /** Optional legacy code/parent/sort metadata kept for compatibility. */
    @Column(name = "code", length = 10)
    private String code;

    @Column(name = "parent_id")
    private Long parentId;

    @Column(name = "sort_order")
    private Integer sortOrder;

    @Column(nullable = false, length = 100)
    @Builder.Default
    private String country = "India";

    @Column(nullable = false, length = 100)
    private String state;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 10)
    private String pincode;

    @Column(name = "is_active", nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        // Ensure legacy NOT NULL column always has a value
        if (name == null || name.isBlank()) {
            if (city != null && state != null) {
                this.name = city + ", " + state;
            } else if (city != null) {
                this.name = city;
            } else if (state != null) {
                this.name = state;
            } else {
                this.name = "Location";
            }
        }

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (country == null || country.isBlank()) {
            country = "India";
        }
        if (isActive == null) {
            isActive = true;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
        // Keep name in sync if it was never manually customised
        if (name == null || name.isBlank() || "Location".equals(name)) {
            if (city != null && state != null) {
                this.name = city + ", " + state;
            } else if (city != null) {
                this.name = city;
            } else if (state != null) {
                this.name = state;
            }
        }
    }

    // Helper methods
    public String getFullAddress() {
        return city + ", " + state + ", " + country + " - " + pincode;
    }

    public boolean isValidPincode() {
        return pincode != null && pincode.matches("\\d{6}");
    }
}
