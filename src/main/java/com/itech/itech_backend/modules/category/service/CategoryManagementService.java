package com.itech.itech_backend.modules.category.service;

import com.itech.itech_backend.modules.category.dto.CategoryDTO;
import com.itech.itech_backend.modules.category.dto.CreateCategoryRequest;
import com.itech.itech_backend.modules.category.model.Category;
import com.itech.itech_backend.modules.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryManagementService {

    private final CategoryRepository categoryRepository;

    /**
     * Get full 3-level category hierarchy
     */
    public List<CategoryDTO> getCategoryTree() {
        List<Category> rootCategories = categoryRepository.findByParentCategoryIsNullAndIsActiveTrueOrderByDisplayOrderAsc();
        return rootCategories.stream()
                .map(this::convertToCategoryDTOWithChildren)
                .collect(Collectors.toList());
    }

    /**
     * Get children of a specific category (direct children only)
     */
    public List<CategoryDTO> getCategoryChildren(Long parentId) {
        List<Category> children = categoryRepository.findByParentCategoryIdAndIsActiveTrueOrderByDisplayOrderAsc(parentId);
        return children.stream()
                .map(this::convertToCategoryDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get specific category with children
     */
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
        return convertToCategoryDTOWithChildren(category);
    }

    /**
     * Create new category with hierarchy validation
     */
    @Transactional
    public CategoryDTO createCategory(CreateCategoryRequest request) {
        // Validate level and parent relationship
        if (request.getCategoryLevel() < 0 || request.getCategoryLevel() > 2) {
            throw new IllegalArgumentException("Invalid category level. Must be 0 (Main), 1 (Sub), or 2 (Micro)");
        }

        if (request.getCategoryLevel() > 0 && request.getParentCategoryId() == null) {
            throw new IllegalArgumentException("Parent category required for level " + request.getCategoryLevel());
        }

        // Check for duplicate name within same parent
        if (request.getParentCategoryId() != null) {
            List<Category> siblings = categoryRepository.findByParentCategoryIdAndIsActiveTrueOrderByDisplayOrderAsc(
                    request.getParentCategoryId());
            boolean isDuplicate = siblings.stream()
                    .anyMatch(s -> s.getName().equalsIgnoreCase(request.getName()));
            if (isDuplicate) {
                throw new IllegalArgumentException("Category name already exists under this parent");
            }
        }

        Category parentCategory = null;
        if (request.getParentCategoryId() != null) {
            parentCategory = categoryRepository.findById(request.getParentCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Parent category not found"));
            
            // Validate parent level is one less than child
            if (parentCategory.getCategoryLevel() != request.getCategoryLevel() - 1) {
                throw new IllegalArgumentException("Invalid parent-child level relationship");
            }
        }

        Category newCategory = Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .categoryLevel(request.getCategoryLevel())
                .parentCategory(parentCategory)
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .isActive(request.getIsActive())
                .visibleToVendors(request.getVisibleToVendors())
                .visibleToCustomers(request.getVisibleToCustomers())
                .build();

        Category saved = categoryRepository.save(newCategory);
        log.info("Created category: {} (level {})", saved.getName(), saved.getCategoryLevel());
        return convertToCategoryDTO(saved);
    }

    /**
     * Update category
     */
    @Transactional
    public CategoryDTO updateCategory(Long id, CreateCategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));

        // Don't allow changing level or parent
        if (!category.getCategoryLevel().equals(request.getCategoryLevel())) {
            throw new IllegalArgumentException("Cannot change category level");
        }

        // Update allowed fields
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : category.getDisplayOrder());
        category.setIsActive(request.getIsActive());
        category.setVisibleToVendors(request.getVisibleToVendors());
        category.setVisibleToCustomers(request.getVisibleToCustomers());

        Category updated = categoryRepository.save(category);
        log.info("Updated category: {} (id: {})", updated.getName(), id);
        return convertToCategoryDTO(updated);
    }

    /**
     * Soft delete category (mark as inactive)
     */
    @Transactional
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));

        category.setIsActive(false);
        categoryRepository.save(category);
        log.info("Deleted category: {} (soft delete)", category.getName());
    }

    /**
     * Reorder categories at same level
     */
    @Transactional
    public void reorderCategories(List<Long> categoryIds) {
        for (int i = 0; i < categoryIds.size(); i++) {
            final int index = i;
            Long catId = categoryIds.get(i);
            Category category = categoryRepository.findById(catId)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + catId));
            category.setDisplayOrder(index);
            categoryRepository.save(category);
        }
        log.info("Reordered {} categories", categoryIds.size());
    }

    // Helper methods

    private CategoryDTO convertToCategoryDTO(Category category) {
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .categoryLevel(category.getCategoryLevel())
                .parentCategoryId(category.getParentCategory() != null ? category.getParentCategory().getId() : null)
                .displayOrder(category.getDisplayOrder())
                .isActive(category.getIsActive())
                .visibleToVendors(category.getVisibleToVendors())
                .visibleToCustomers(category.getVisibleToCustomers())
                .build();
    }

    private CategoryDTO convertToCategoryDTOWithChildren(Category category) {
        List<Category> children = categoryRepository.findByParentCategoryIdAndIsActiveTrueOrderByDisplayOrderAsc(category.getId());
        List<CategoryDTO> childrenDTOs = new ArrayList<>();
        for (Category child : children) {
            // For grandchildren, fetch if level < 2
            if (child.getCategoryLevel() < 2) {
                childrenDTOs.add(convertToCategoryDTOWithChildren(child));
            } else {
                childrenDTOs.add(convertToCategoryDTO(child));
            }
        }

        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .categoryLevel(category.getCategoryLevel())
                .parentCategoryId(category.getParentCategory() != null ? category.getParentCategory().getId() : null)
                .displayOrder(category.getDisplayOrder())
                .isActive(category.getIsActive())
                .visibleToVendors(category.getVisibleToVendors())
                .visibleToCustomers(category.getVisibleToCustomers())
                .children(childrenDTOs)
                .build();
    }
}
