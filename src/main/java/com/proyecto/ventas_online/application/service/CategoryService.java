package com.proyecto.ventas_online.application.service;

import com.proyecto.ventas_online.application.ports.in.category.*;
import com.proyecto.ventas_online.application.ports.out.CategoryRepositoryPort;
import com.proyecto.ventas_online.application.ports.out.ProductRepositoryPort;
import com.proyecto.ventas_online.domain.exception.category.CategoryInUseException;
import com.proyecto.ventas_online.domain.exception.category.CategoryNotFoundException;
import com.proyecto.ventas_online.domain.exception.category.DuplicateCategoryException;
import com.proyecto.ventas_online.domain.model.Category;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class CategoryService implements
        CreateCategoryUseCase,
        GetAllCategoryUseCase,
        GetCategoryUseCase,
        UpdateCategoryUseCase,
        DeleteCategoryUseCase {

    private final CategoryRepositoryPort categoryRepository;
    private final ProductRepositoryPort productRepository;

    @Override
    public Category createCategory(Category categoryToSave) {
        if (categoryAlreadyExist(categoryToSave)){
            throw new DuplicateCategoryException(categoryToSave.getName());
        }
        return categoryRepository.saveCategory(categoryToSave);
    }

    @Override
    public List<Category> getAllCategory() {
        return categoryRepository.getAll();
    }

    @Override
    public Category findCategoryById(UUID idCategory) {
        return categoryRepository.findCategoryById(idCategory)
                .orElseThrow(() -> new CategoryNotFoundException(idCategory));
    }

    @Override
    public Category updateCategory(Category categoryToUpdated) {
        categoryRepository.findCategoryById(categoryToUpdated.getId())
                .orElseThrow(() -> new CategoryNotFoundException(categoryToUpdated.getId()));

        if (categoryAlreadyExist(categoryToUpdated)){
            throw new DuplicateCategoryException(categoryToUpdated.getName());
        }

        return categoryRepository.updateCategory(categoryToUpdated);
    }

    @Override
    public void deleteCategory(UUID id) {
        Category category = categoryRepository.findCategoryById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        long inUse = productRepository.getAll().stream()
                .filter(p -> id.equals(p.getIdCategory()))
                .count();
        if (inUse > 0) {
            throw new CategoryInUseException(category.getName(), inUse);
        }
        categoryRepository.deleteCategory(id);
    }

    private boolean categoryAlreadyExist(Category category){
        Optional<Category> categoryAux = getAllCategory().stream()
                .filter(
                        categoryInMemory -> categoryInMemory.getName().toLowerCase()
                                .equalsIgnoreCase(category.getName().toLowerCase()))
                .findFirst();

        return categoryAux.isPresent();
    }
}
