package com.itech.itech_backend.modules.shared.controller;

import com.itech.itech_backend.modules.core.model.User;
import com.itech.itech_backend.modules.core.repository.UserRepository;
import com.itech.itech_backend.modules.shared.model.Notification;
import com.itech.itech_backend.modules.shared.service.NotificationService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("isAuthenticated()")
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getUserNotifications(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Long userId = getCurrentUserId();
        Pageable pageable = PageRequest.of(page, size);

        Page<Notification> notificationPage = notificationService.getUserNotifications(userId, pageable);
        List<NotificationDto> notifications = notificationPage.getContent()
                .stream()
                .map(NotificationDto::fromEntity)
                .collect(Collectors.toList());

        long unreadCount = notificationService.getUnreadNotificationCount(userId);

        Map<String, Object> response = new HashMap<>();
        // Shape used by notificationApi
        response.put("notifications", notifications);
        response.put("hasMore", notificationPage.hasNext());
        response.put("totalPages", notificationPage.getTotalPages());
        // Shape used by additionalApi.notifications
        response.put("content", notifications);
        response.put("totalElements", notificationPage.getTotalElements());
        response.put("number", notificationPage.getNumber());
        response.put("unreadCount", unreadCount);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{notificationId}/mark-read")
    public ResponseEntity<NotificationDto> markAsReadPost(@PathVariable Long notificationId) {
        return ResponseEntity.ok(markAsReadInternal(notificationId));
    }

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDto> markAsReadPut(@PathVariable Long notificationId) {
        return ResponseEntity.ok(markAsReadInternal(notificationId));
    }

    @PostMapping("/mark-all-read")
    public ResponseEntity<Void> markAllAsReadPost() {
        markAllAsReadInternal();
        return ResponseEntity.ok().build();
    }

    @PutMapping("/mark-all-read")
    public ResponseEntity<Void> markAllAsReadPut() {
        markAllAsReadInternal();
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{notificationId}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long notificationId) {
        Long userId = getCurrentUserId();
        notificationService.deleteNotification(notificationId, userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/unread-count")
    public ResponseEntity<Long> getUnreadCount() {
        Long userId = getCurrentUserId();
        long count = notificationService.getUnreadNotificationCount(userId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getNotificationSummary() {
        Long userId = getCurrentUserId();
        Map<String, Object> summary = notificationService.getNotificationSummary(userId);

        // Ensure aliases expected by frontend services
        Map<String, Object> response = new HashMap<>(summary);
        Object unreadCount = summary.getOrDefault("unreadCount", 0L);
        Object totalCount = summary.getOrDefault("totalCount", 0L);
        response.put("totalUnread", unreadCount);
        response.put("totalNotifications", totalCount);

        return ResponseEntity.ok(response);
    }

    private NotificationDto markAsReadInternal(Long notificationId) {
        Long userId = getCurrentUserId();
        Notification notification = notificationService.markAsRead(notificationId);

        // Basic ownership check (best-effort)
        if (notification.getUser() != null && !notification.getUser().getId().equals(userId)) {
            log.warn("User {} attempted to mark notification {} that does not belong to them", userId, notificationId);
        }

        return NotificationDto.fromEntity(notification);
    }

    private void markAllAsReadInternal() {
        Long userId = getCurrentUserId();
        notificationService.markAllAsRead(userId);
    }

    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException("Unauthenticated access to notifications");
        }

        String emailOrPhone = authentication.getName();
        return userRepository.findByEmailOrPhone(emailOrPhone, emailOrPhone)
                .map(User::getId)
                .orElseThrow(() -> new IllegalStateException("User not found for principal: " + emailOrPhone));
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class NotificationDto {
        private Long id;
        private String title;
        private String message;
        private String type;
        private String relatedEntityId;
        private String actionUrl;
        private String metadata;
        private boolean isRead;
        private LocalDateTime createdAt;
        private LocalDateTime readAt;

        public static NotificationDto fromEntity(Notification notification) {
            if (notification == null) return null;
            return NotificationDto.builder()
                    .id(notification.getId())
                    .title(notification.getTitle())
                    .message(notification.getMessage())
                    .type(notification.getType() != null ? notification.getType().name() : null)
                    .relatedEntityId(notification.getRelatedEntityId())
                    .actionUrl(notification.getActionUrl())
                    .metadata(notification.getMetadata())
                    .isRead(notification.isRead())
                    .createdAt(notification.getCreatedAt())
                    .readAt(notification.getReadAt())
                    .build();
        }
    }
}
