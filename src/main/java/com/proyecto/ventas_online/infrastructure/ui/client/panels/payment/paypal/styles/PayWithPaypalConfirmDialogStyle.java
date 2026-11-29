package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal.styles;

import com.formdev.flatlaf.FlatClientProperties;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal.PayWithPaypalConfirmDialog;

public class PayWithPaypalConfirmDialogStyle {
    private static final String STR_COLOR_BUTTON_BG = "background: $Button.background;";

    private PayWithPaypalConfirmDialogStyle(){}
    
    public static void initStyle(PayWithPaypalConfirmDialog dialog){
        panelStyles(dialog);
    }
    
    private static void panelStyles(PayWithPaypalConfirmDialog dialog){
        panelBgTitleStyle(dialog);
    }
    
    private static void panelBgTitleStyle(PayWithPaypalConfirmDialog dialog){
        dialog.getPanelBgTitle().putClientProperty(FlatClientProperties.STYLE,
                STR_COLOR_BUTTON_BG);
    }
}
