package com.proyecto.ventas_online.domain.exception.category;

import com.proyecto.ventas_online.domain.exception.DomainException;

public class CategoryInUseException extends DomainException {
    public CategoryInUseException(String categoryName, long productCount) {
        super("The category «" + categoryName + "» cannot be deleted; it has"
                + productCount + (productCount == 1 ? " associated product" : " associated products."));
    }
}
