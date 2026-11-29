package com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.icons.FlatSearchIcon;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.SalesManagementPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class SalesManagementPanelStyle {
    private static final String ARC_30 = "arc: 30;";
    private static final Color COLOR_SELECTION_COMBOBOX = UIManager.getColor("ComboBox.selectionBackground");
    private static final Map<String, String> KNOWN = Map.of(
            "tx id", "el", "cliente", "el",
            "total", "el", "m. pago", "el",
            "fecha", "la", "estado", "el");

    private SalesManagementPanelStyle(){}

    public static void initStyle(SalesManagementPanel panel){
        textfieldStyles(panel);
        panelStyles(panel);
    }

    private static void textfieldStyles(SalesManagementPanel panel){
        txtSearchStyle(panel);
    }

    private static void panelStyles(SalesManagementPanel panel){
        panelConteinerFormsStyle(panel);
        panelConteinerTableStyle(panel);
        panelBgStyle(panel);
    }

    private static void txtSearchStyle(SalesManagementPanel panel){
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getFlatSearchIcon());
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar...");

        listenerTxtSearchPlaceholder(panel);
    }

    private static void listenerTxtSearchPlaceholder(SalesManagementPanel panel){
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

    private static void panelBgStyle(SalesManagementPanel panel){
        panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerFormsStyle(SalesManagementPanel panel){
        panel.getPanelConteinerForms().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerTableStyle(SalesManagementPanel panel){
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
}
