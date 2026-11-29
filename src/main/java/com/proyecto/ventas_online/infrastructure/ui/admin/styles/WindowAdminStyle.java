package com.proyecto.ventas_online.infrastructure.ui.admin.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.proyecto.ventas_online.infrastructure.ui.admin.WindowAdmin;

import javax.swing.*;
import java.awt.*;

public class WindowAdminStyle {

    private static final String ARC_30 = "arc: 30;";
    private static final String COLOR_SELECTION_COMBOBOX = "background: $ComboBox.selectionBackground;";
    private static final String COLOR_BUTTON_BG = "background: $Button.background;";
    private static final String H1 = "font: bold 24;";

    private WindowAdminStyle(){}
    
    public static void initStyle(WindowAdmin frame){
        panelStyles(frame);
        buttonStyles(frame);
        labelStyles(frame);
    }
    
    private static void panelStyles(WindowAdmin frame){
        frame.getButtonsPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30 + COLOR_SELECTION_COMBOBOX);
        frame.getConteinerPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getTitlePanel().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getMainPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBg().putClientProperty(FlatClientProperties.STYLE, COLOR_BUTTON_BG);
    }
    
    private static void buttonStyles(WindowAdmin frame){
        frame.getBtnDashboard().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBtnProducts().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBtnSales().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBtnCategories().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBtnUsers().putClientProperty(FlatClientProperties.STYLE, ARC_30);
        frame.getBtnLogout().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void labelStyles(WindowAdmin frame){
        frame.getLabelTitle().putClientProperty(FlatClientProperties.STYLE, H1);
    }
}
