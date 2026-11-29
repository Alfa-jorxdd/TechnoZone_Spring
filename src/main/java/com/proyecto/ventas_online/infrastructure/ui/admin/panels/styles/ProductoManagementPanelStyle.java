package com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.icons.FlatSearchIcon;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.ProductoManagementPanel;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.SalesManagementPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ProductoManagementPanelStyle {
    private static final String ARC_30 = "arc: 30;";
    private static final Color COLOR_BUTTON_BG = UIManager.getColor("Button.background");
    private static final Color COLOR_SELECTION_COMBOBOX = UIManager.getColor("ComboBox.selectionBackground");
    private static final Map<String, String> KNOWN = Map.of(
            "id", "el", "nombre", "el", "precio", "el",
            "categoria", "la", "stock", "la");

    private ProductoManagementPanelStyle(){}

    public static void initStyle(ProductoManagementPanel panel){
        textfieldStyles(panel);
        comboboxStyles(panel);
        spinnerStyles(panel);
        buttonStyles(panel);
        panelStyles(panel);
    }

    private static void textfieldStyles(ProductoManagementPanel panel){
        textNameProductStyle(panel);
        txtSearchStyle(panel);
        txtPathImageStyle(panel);
    }

    private static void comboboxStyles(ProductoManagementPanel panel){
        boxCategoryStyle(panel);
        boxFilterStyle(panel);
        boxOderStyle(panel);
    }

    private static void spinnerStyles(ProductoManagementPanel panel){
        spinnerPriceStyle(panel);
        spinnerStockStyle(panel);
    }

    private static void buttonStyles(ProductoManagementPanel panel){
        buttonClearStyle(panel);
    }

    private static void panelStyles(ProductoManagementPanel panel){
        panelBgStyle(panel);
        panelConteinerFormsStyle(panel);
        panelConteinerTableStyle(panel);
    }

    private static void textNameProductStyle(ProductoManagementPanel panel){
        FlatSVGIcon nameProductIcon = new FlatSVGIcon("svg/name_product_svg.svg", 16, 16);
        nameProductIcon.setColorFilter(new FlatSVGIcon.ColorFilter(color -> COLOR_BUTTON_BG));
        panel.getTxtName().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, nameProductIcon);
        panel.getTxtName().putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
    }

    private static void txtSearchStyle(ProductoManagementPanel panel){
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getFlatSearchIcon());
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar...");

        listenerTxtSearchPlaceholder(panel);
    }

    private static void txtPathImageStyle(ProductoManagementPanel panel){
        panel.getTxtPathImage().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/path_product_svg.svg"));
    }

    private static void listenerTxtSearchPlaceholder(ProductoManagementPanel panel){
        panel.getBoxFilter().addActionListener(e -> {
            String selected = (String) panel.getBoxFilter().getSelectedItem();
            panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,
                        selected.equals("Ninguno") ? "Buscar..." : "Ingrese " + getArticle(selected) + " " + selected);
        });
    }

    private static String getArticle(String noun) {
        String n = noun.trim().toLowerCase();
        return KNOWN.get(n);
    }

    private static void boxCategoryStyle(ProductoManagementPanel panel){
        panel.getBoxCategorie().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/category_svg.svg"));
    }

    private static void boxOderStyle(ProductoManagementPanel panel){
        panel.getBoxOrder().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/order_svg.svg"));
    }

    private static void boxFilterStyle(ProductoManagementPanel panel){
        panel.getBoxFilter().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/filter_svg.svg"));
    }

    private static void spinnerPriceStyle(ProductoManagementPanel panel){
        panel.getSpinerPrice().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/price_product_svg.svg"));
    }

    private static void spinnerStockStyle(ProductoManagementPanel panel){
        panel.getSpinerStock().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/stock_product_svg.svg"));
    }

    private static void buttonClearStyle(ProductoManagementPanel panel){
        panel.getBtnClear().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/clear_svg.svg"));
    }

    private static void panelBgStyle(ProductoManagementPanel panel){
        panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerFormsStyle(ProductoManagementPanel panel){
        panel.getPanelConteinerForms().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerTableStyle(ProductoManagementPanel panel){
        panel.getPanelConteinerTable().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static Icon getFlatSearchIcon(){
        return new FlatSearchIcon() {
            @Override
            protected void paintIcon(Component c, Graphics2D g) {
                g.setColor(UIManager.getColor(COLOR_SELECTION_COMBOBOX));
                super.paintIcon(c, g);
            }
        };
    }

    private static FlatSVGIcon getIconWithColorSelectionCombobox(String path_svg){
        FlatSVGIcon icon = new FlatSVGIcon(path_svg, 16,16);
        icon.setColorFilter(new FlatSVGIcon.ColorFilter(color -> COLOR_SELECTION_COMBOBOX));
        return icon;
    }
}
