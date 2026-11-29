package com.proyecto.ventas_online.application.ports.in.category;

import java.util.UUID;

public interface DeleteCategoryUseCase {
    void deleteCategory(UUID id);
}
