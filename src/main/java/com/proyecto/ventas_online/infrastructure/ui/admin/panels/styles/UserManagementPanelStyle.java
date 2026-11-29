package com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.icons.FlatSearchIcon;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.UserManagementPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class UserManagementPanelStyle {
    private static final String ARC_30 = "arc: 30;";

    private static final Color COLOR_SELECTION_COMBOBOX = UIManager.getColor("ComboBox.selectionBackground");
    private static final Map<String, String> KNOWN = Map.of(
            "id", "el", "nombre", "el",
            "apellido", "el", "email", "el",
            "rol", "el");

    private UserManagementPanelStyle(){}

    public static void initStyle(UserManagementPanel panel){
        textfieldStyles(panel);
        panelStyles(panel);
    }

    private static void textfieldStyles(UserManagementPanel panel){
        txtNameUserStyle(panel);
        txtLastNameStyle(panel);
        txtEmailStyle(panel);
        txtPwdStyle(panel);
        txtConfirmPwdStyle(panel);
        txtSearchStyle(panel);
    }

    private static void panelStyles(UserManagementPanel panel){
        panelConteinerFormsStyle(panel);
        panelConteinerTableStyle(panel);
        panelBgStyle(panel);
    }

    private static void txtNameUserStyle(UserManagementPanel panel){
        panel.getTxtName().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/user_svg.svg"));
    }

    private static void txtLastNameStyle(UserManagementPanel panel){
        panel.getTxtLastName().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/lastname_svg.svg"));
    }

    private static void txtEmailStyle(UserManagementPanel panel){
        panel.getTxtEmail().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/email_svg.svg"));
    }

    private static void txtPwdStyle(UserManagementPanel panel){
        panel.getTxtPwd().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/pwd_svg.svg"));
    }

    private static void txtConfirmPwdStyle(UserManagementPanel panel){
        panel.getTxtConfirmPwd().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getIconWithColorSelectionCombobox("svg/pwd_svg.svg"));
    }

    private static void txtSearchStyle(UserManagementPanel panel){
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, getFlatSearchIcon());
        panel.getTxtSearch().putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
        panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar...");

        listenerTxtSearchPlaceholder(panel);
    }

    private static void listenerTxtSearchPlaceholder(UserManagementPanel panel){
        panel.getBoxFilter().addActionListener(e -> {
            String selected = (String) panel.getBoxFilter().getSelectedItem();
            panel.getTxtSearch().putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,
                    selected.equals("Ninguno") ? "Buscar..." : "Ingrese " + getArticle(selected) + " " + selected);
        });
    }

    private static void panelBgStyle(UserManagementPanel panel){
        panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerFormsStyle(UserManagementPanel panel){
        panel.getPanelConteinerForms().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelConteinerTableStyle(UserManagementPanel panel){
        panel.getPanelConteinerTable().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static String getArticle(String noun) {
        String n = noun.trim().toLowerCase();
        return KNOWN.get(n);
    }

    private static FlatSVGIcon getIconWithColorSelectionCombobox(String path_svg){
        FlatSVGIcon icon = new FlatSVGIcon(path_svg, 16,16);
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
