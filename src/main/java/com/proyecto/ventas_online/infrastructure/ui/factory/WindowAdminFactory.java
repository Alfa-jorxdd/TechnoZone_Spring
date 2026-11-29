package com.proyecto.ventas_online.infrastructure.ui.factory;

import com.proyecto.ventas_online.domain.model.Role;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.AuthApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CategoryApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.ProductApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.UserApi;
import com.proyecto.ventas_online.infrastructure.ui.admin.WindowAdmin;
import com.proyecto.ventas_online.infrastructure.ui.WindowUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WindowAdminFactory extends WindowFactory {

    private final ProductApi productApi;
    private final CategoryApi categoryApi;
    private final UserApi userApi;
    private final PurchaseApi purchaseApi;
    private final AuthApi authApi;

    @Override
    public Role role() {
        return Role.ADMIN;
    }

    @Override
    public WindowUser createWindow(Runnable r) {
        return new WindowAdmin(
                r, productApi, categoryApi,
                userApi, purchaseApi, authApi);
    }
}
