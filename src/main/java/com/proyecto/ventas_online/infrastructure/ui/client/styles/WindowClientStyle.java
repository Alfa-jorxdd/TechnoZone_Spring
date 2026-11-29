package com.proyecto.ventas_online.infrastructure.ui.client.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.proyecto.ventas_online.infrastructure.ui.client.WindowClient;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class WindowClientStyle {
    private static final String ARC_30 = "arc: 30;";
    private static final String COLOR_SELECTION_COMBOBOX = "background: $ComboBox.selectionBackground;";
    private static final String STR_COLOR_BUTTON_BG = "background: $Button.background;";
    private static final Color COLOR_BUTTON_BG = UIManager.getColor("Button.background");

    private static final String FONT_SIZE_18 = "font: bold 18;";
    private static final String FONT_SIZE_12_NO_BOLD = "font: 12;";
    private static final String FONT_SIZE_32 = "font: bold 32;";


    private WindowClientStyle(){}

    public static void initStyle(WindowClient frame){
        panelStyles(frame);
        labelStyles(frame);
        buttonStyles(frame);
    }

    private static void panelStyles(WindowClient frame){
        panelNameClientStyle(frame);
        panelExtra_1Style(frame);
        panelTitleStyle(frame);
        panelBgOptionsStyle(frame);
        panelContainerStyle(frame);
    }

    private static void labelStyles(WindowClient frame){
        labelNameClientStyle(frame);
        labelTitleStyle(frame);
    }

    private static void buttonStyles(WindowClient frame){
        btnInicioStyle(frame);
        btnCarritoStyle(frame);
        btnHistorialStyle(frame);
        btnLogoutStyle(frame);
    }

    private static void panelNameClientStyle(WindowClient frame){
        frame.getPanelNameClient().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void panelExtra_1Style(WindowClient frame){
        frame.getPanelExtra_1().putClientProperty(FlatClientProperties.STYLE, ARC_30
        + STR_COLOR_BUTTON_BG);
    }

    private static void panelTitleStyle(WindowClient frame){
        frame.getPanelTitle().putClientProperty(FlatClientProperties.STYLE, ARC_30
        + COLOR_SELECTION_COMBOBOX);
    }

    private static void panelBgOptionsStyle(WindowClient frame){
        frame.getBgOptions().putClientProperty(FlatClientProperties.STYLE, ARC_30
        + COLOR_SELECTION_COMBOBOX);
    }

    private static void panelContainerStyle(WindowClient frame){
        frame.getContentPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30);
    }

    private static void labelNameClientStyle(WindowClient frame){
        frame.getLabelNameClient().putClientProperty(FlatClientProperties.STYLE,
                FONT_SIZE_18);
    }

    private static void labelTitleStyle(WindowClient frame){
        frame.getLabelTitle().putClientProperty(FlatClientProperties.STYLE,
                FONT_SIZE_18);
    }

    private static void btnInicioStyle(WindowClient frame){
        frame.getBtnInicio().putClientProperty(FlatClientProperties.STYLE,
                STR_COLOR_BUTTON_BG);
        listenerBtnChangeColor(frame.getBtnInicio());
    }
    private static void btnCarritoStyle(WindowClient frame){
        frame.getBtnCarrito().putClientProperty(FlatClientProperties.STYLE,
                STR_COLOR_BUTTON_BG);
        listenerBtnChangeColor(frame.getBtnCarrito());
    }
    private static void btnHistorialStyle(WindowClient frame){
        frame.getBtnHistorial().putClientProperty(FlatClientProperties.STYLE,
                STR_COLOR_BUTTON_BG);
        listenerBtnChangeColor(frame.getBtnHistorial());
    }
    private static void btnLogoutStyle(WindowClient frame){
        frame.getBtnLogout().putClientProperty(FlatClientProperties.STYLE,
                STR_COLOR_BUTTON_BG);
        listenerBtnChangeColor(frame.getBtnLogout());
    }

    public static void listenerBtnChangeColor(JPanel panel){
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(UIManager.getColor("Panel.background"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                panel.setBackground(COLOR_BUTTON_BG);
            }
        });
    }
}
