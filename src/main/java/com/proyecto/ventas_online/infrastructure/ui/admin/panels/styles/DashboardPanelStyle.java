package com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.DashboardPanel;

public class DashboardPanelStyle {
    private static final String ARC_30 = "arc: 30;";
    private static final String COLOR_BUTTON_BG = "background: $Button.background;";
    private static final String COLOR_PANEL_BG = "background: $Panel.background;";
    private static final String FONT_SIZE_18 = "font: bold 18;";
    private static final String FONT_SIZE_12_NO_BOLD = "font: 12;";
    private static final String FONT_SIZE_32 = "font: bold 32;";

   private DashboardPanelStyle(){}

    public static void initStyle(DashboardPanel panel){
        panelStyle(panel);
        labelStyles(panel);
    }

    private static void panelStyle(DashboardPanel panel){
       panel.putClientProperty(FlatClientProperties.STYLE, ARC_30);

       panel.getSalesPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30 + COLOR_BUTTON_BG);
       panel.getClientsPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30 + COLOR_BUTTON_BG);
       panel.getEarningsPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30 + COLOR_BUTTON_BG);
       panel.getLowStockPanel().putClientProperty(FlatClientProperties.STYLE, ARC_30 + COLOR_BUTTON_BG);
    }

    private static void labelStyles(DashboardPanel panel){
       labelTitleStyles(panel);
       metricLabelStyles(panel);
    }

    private static void labelTitleStyles(DashboardPanel panel){
        panel.getLabelTitleEarrings().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_12_NO_BOLD + COLOR_PANEL_BG);
        panel.getLabelTitleClients().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_12_NO_BOLD + COLOR_PANEL_BG);
        panel.getLabelTitleSales().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_12_NO_BOLD + COLOR_PANEL_BG);
        panel.getLabelTitleLowStock().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_12_NO_BOLD + COLOR_PANEL_BG);

        panel.getLabelTitileCurrentSales().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_18 + COLOR_PANEL_BG);
    }

    private static void metricLabelStyles(DashboardPanel panel){
        panel.getLabelEarnings().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_32 + COLOR_PANEL_BG);
        panel.getLabelClients().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_32 + COLOR_PANEL_BG);
        panel.getLabelSales().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_32 + COLOR_PANEL_BG);
        panel.getLabelLowStock().putClientProperty(FlatClientProperties.STYLE, FONT_SIZE_32 + COLOR_PANEL_BG);
    }
}
