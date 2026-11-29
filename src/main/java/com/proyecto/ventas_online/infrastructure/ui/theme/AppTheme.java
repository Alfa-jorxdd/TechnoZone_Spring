package com.proyecto.ventas_online.infrastructure.ui.theme;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;

import javax.swing.*;
import java.awt.*;

public class AppTheme {
    public static void setup(){
        FlatMacDarkLaf.setup();
        generalStyle();
    }

    private static void generalStyle(){
        tableStyles();
        buttonStyles();
        labelStyles();
        textFieldStiles();
    }

    private static void tableStyles(){
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", true);
        UIManager.put("Table.alternateRowColor", UIManager.getColor("Panel.background"));
    }

    private static void buttonStyles(){
        UIManager.put("Button.arc", 30);
    }

    private static void labelStyles(){
        UIManager.put("Label.foreground", Color.WHITE);
    }

    private static void textFieldStiles(){
        UIManager.put("TextComponent.arc", 20);
    }
}
