package com.itech.itech_backend.modules.category.controller;

import com.itech.itech_backend.modules.category.dto.CategoryDTO;
import com.itech.itech_backend.modules.category.dto.CreateCategoryRequest;
import com.itech.itech_backend.modules.category.service.CategoryManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PublicCategoryController {

    private final CategoryManagementService categoryManagementService;

    // =============== PUBLIC READ ENDPOINTS ===============

    /**
     * Get full 3-level category hierarchy (Main -> Sub -> Micro)
     */
    @GetMapping("/api/public/categories/tree")
    public ResponseEntity<List<CategoryDTO>> getCategoryTree() {
        List<CategoryDTO> tree = categoryManagementService.getCategoryTree();
        return ResponseEntity.ok(tree);
    }

    /**
     * Get root categories (Level 0)
     */
    @GetMapping("/api/public/categories/roots")
    public ResponseEntity<List<CategoryDTO>> getRootCategories() {
        List<CategoryDTO> roots = categoryManagementService.getCategoryTree();
        return ResponseEntity.ok(roots);
    }

    /**
     * Get children of a category (for cascading selects)
     */
    @GetMapping("/api/public/categories/{parentId}/children")
    public ResponseEntity<List<CategoryDTO>> getCategoryChildren(@PathVariable Long parentId) {
        List<CategoryDTO> children = categoryManagementService.getCategoryChildren(parentId);
        return ResponseEntity.ok(children);
    }

    /**
     * Get category details with children
     */
    @GetMapping("/api/public/categories/{id}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
        CategoryDTO category = categoryManagementService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    // =============== ADMIN/DATA-ENTRY ENDPOINTS ===============

    /**
     * Create new category (admin only)
     */
    @PostMapping("/api/admin/categories")
    public ResponseEntity<CategoryDTO> createCategory(
            @Valid @RequestBody CreateCategoryRequest request) {
        CategoryDTO created = categoryManagementService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update category (admin only)
     */
    @PutMapping("/api/admin/categories/{id}")
    public ResponseEntity<CategoryDTO> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CreateCategoryRequest request) {
        CategoryDTO updated = categoryManagementService.updateCategory(id, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete category (soft delete - admin only)
     */
    @DeleteMapping("/api/admin/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryManagementService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Reorder categories at same level
     */
    @PostMapping("/api/admin/categories/reorder")
    public ResponseEntity<Void> reorderCategories(@RequestBody List<Long> categoryIds) {
        categoryManagementService.reorderCategories(categoryIds);
        return ResponseEntity.ok().build();
    }
}
