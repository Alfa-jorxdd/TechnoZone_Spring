package com.proyecto.ventas_online.infrastructure.ui.client.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.ProductsPanel;

public class ProductsPanelStyle {
    private static final String ARC_30 = "arc: 30;";

    private ProductsPanelStyle(){}

    public static void initStyle(ProductsPanel panel){
        panelStyles(panel);
    }

    private static void panelStyles(ProductsPanel panel){
        panelBgStyle(panel);
    }

    private static void panelBgStyle(ProductsPanel panel){
        panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }
}
