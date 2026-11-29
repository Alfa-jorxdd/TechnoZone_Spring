package com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.icons.FlatSearchIcon;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.CategoryManagementPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class CategoryManagementPanelStyle {
    private static final String ARC_30 = "arc: 30;";
    private static final Color COLOR_SELECTION_COMBOBOX = UIManager.getColor("ComboBox.selectionBackground");
    private static final Map<String, String> KNOWN = Map.of(
            "id", "el", "nombre", "el");

    private CategoryManagementPanelStyle(){}

    public static void initStyle(CategoryManagementPanel panel){
        textfieldStyles(panel);
        panelStyles(panel);
    }

    private static void textfieldStyles(CategoryManagementPanel panel){
        txtSearchStyle(panel);
        txtNameCategory(panel);
    }

    private static void panelStyles(CategoryManagementPanel panel){
        panelConteinerFormsStyle(panel);
        panelConteinerTableStyle(panel);
        panelBgStyle(panel);
    }

    private static void txtNameCategory(CategoryManagementPanel panel){
        panel.getTxtName().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox());
    }

    private static void txtSearchStyle(CategoryManagementPanel panel){
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getFlatSearchIcon());
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar...");

        listenerTxtSearchPlaceholder(panel);
    }

    private static void listenerTxtSearchPlaceholder(CategoryManagementPanel panel){
        panel.getBoxFilter().addActionListener(e -> {
            String selected = (String) panel.getBoxFilter().getSelectedItem();
            panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,
                    selected.equals("Ninguno") ? "Buscar..." : "Ingrese " + getArticle(selected) + " " + selected);
        });
    }

    private static void panelBgStyle(CategoryManagementPanel panel){
        panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerFormsStyle(CategoryManagementPanel panel){
        panel.getPanelConteinerForms().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerTableStyle(CategoryManagementPanel panel){
        panel.getPanelConteinerTable().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static String getArticle(String noun) {
        String n = noun.trim().toLowerCase();
        return KNOWN.get(n);
    }

    private static FlatSVGIcon getIconWithColorSelectionCombobox(){
        FlatSVGIcon icon = new FlatSVGIcon("svg/category_svg.svg", 16,16);
        icon.setColorFilter(new FlatSVGIcon.ColorFilter(color -> COLOR_SELECTION_COMBOBOX));
        return icon;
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
}
