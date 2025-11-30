package com.itech.itech_backend.modules.dataentry.controller;

import com.itech.itech_backend.modules.category.model.Category;
import com.itech.itech_backend.modules.category.repository.CategoryRepository;
import com.itech.itech_backend.modules.category.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/data-entry/categories")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryManagementController {

    private final CategoryRepository categoryRepository;
    private final CategoryService categoryService;

    @GetMapping
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> getAllCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String search) {
        try {
            log.info("📋 Get all categories - page: {}, size: {}, search: {}", 
                    page, size, search);

            List<Category> categories;

            if (search != null && !search.trim().isEmpty()) {
                categories = categoryRepository.findByNameContainingIgnoreCase(search);
            } else {
                categories = categoryRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
            }

            int start = page * size;
            int end = Math.min(start + size, categories.size());
            List<Category> pagedCategories = categories.subList(start, end);

            return ResponseEntity.ok(Map.of(
                "success", true,
                "categories", pagedCategories,
                "totalElements", categories.size(),
                "totalPages", (int) Math.ceil((double) categories.size() / size),
                "currentPage", page,
                "size", size
            ));
        } catch (Exception e) {
            log.error("❌ Error fetching categories: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch categories", "message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        try {
            log.info("📋 Get category by id: {}", id);
            Optional<Category> category = categoryRepository.findById(id);
            if (category.isPresent()) {
                return ResponseEntity.ok(Map.of("success", true, "category", category.get()));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            log.error("❌ Error fetching category by id {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch category", "message", e.getMessage()));
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> createCategory(@Valid @RequestBody Category category) {
        try {
            log.info("📝 Creating new category: {}", category.getName());

            // Check if category already exists
            if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
                return ResponseEntity.badRequest()
                    .body(Map.of("error", "Category with this name already exists"));
            }

            Category savedCategory = categoryRepository.save(category);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("success", true, "message", "Category created successfully", "category", savedCategory));
        } catch (Exception e) {
            log.error("❌ Error creating category: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to create category", "message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @Valid @RequestBody Category categoryData) {
        try {
            log.info("✏️ Updating category with id: {}", id);

            Optional<Category> existingCategoryOpt = categoryRepository.findById(id);
            if (existingCategoryOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Category existingCategory = existingCategoryOpt.get();
            existingCategory.setName(categoryData.getName());
            existingCategory.setDescription(categoryData.getDescription());
            existingCategory.setDisplayOrder(categoryData.getDisplayOrder());
            existingCategory.setIsActive(categoryData.getIsActive());
            existingCategory.setIconUrl(categoryData.getIconUrl());
            existingCategory.setMetaTitle(categoryData.getMetaTitle());
            existingCategory.setMetaDescription(categoryData.getMetaDescription());
            existingCategory.setCommissionPercentage(categoryData.getCommissionPercentage());
            existingCategory.setVisibleToVendors(categoryData.getVisibleToVendors());
            existingCategory.setVisibleToCustomers(categoryData.getVisibleToCustomers());

            Category updatedCategory = categoryRepository.save(existingCategory);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Category updated successfully",
                "category", updatedCategory
            ));
        } catch (Exception e) {
            log.error("❌ Error updating category {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to update category", "message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        try {
            log.info("🗑️ Deleting category with id: {}", id);

            Optional<Category> categoryOpt = categoryRepository.findById(id);
            if (categoryOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Category category = categoryOpt.get();
            category.setIsActive(false); // Soft delete
            categoryRepository.save(category);

            return ResponseEntity.ok(Map.of("success", true, "message", "Category deleted successfully"));
        } catch (Exception e) {
            log.error("❌ Error deleting category {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to delete category", "message", e.getMessage()));
        }
    }

    @GetMapping("/hierarchy/tree")
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> getCategoryHierarchy() {
        try {
            log.info("🌳 Get category hierarchy");
            List<Category> rootCategories = categoryRepository.findByParentCategoryIsNullAndIsActiveTrueOrderByDisplayOrderAsc();
            return ResponseEntity.ok(Map.of("success", true, "categories", rootCategories));
        } catch (Exception e) {
            log.error("❌ Error fetching category hierarchy: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch category hierarchy", "message", e.getMessage()));
        }
    }

    @GetMapping("/stats")
    @PreAuthorize("hasRole('DATA_ENTRY') or hasRole('ADMIN')")
    public ResponseEntity<?> getCategoryStats() {
        try {
            List<Category> allCategories = categoryRepository.findAll();
            List<Category> activeCategories = categoryRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
            List<Category> rootCategories = categoryRepository.findByParentCategoryIsNullAndIsActiveTrueOrderByDisplayOrderAsc();

            Map<String, Object> stats = Map.of(
                "totalCategories", allCategories.size(),
                "activeCategories", activeCategories.size(),
                "rootCategories", rootCategories.size(),
                "inactiveCategories", allCategories.size() - activeCategories.size()
            );

            return ResponseEntity.ok(Map.of("success", true, "stats", stats));
        } catch (Exception e) {
            log.error("❌ Error fetching category stats: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch category stats", "message", e.getMessage()));
        }
    }
}
