package com.proyecto.ventas_online.infrastructure.ui.client;

import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.*;
import com.proyecto.ventas_online.infrastructure.dto.user.UserResponse;
import com.proyecto.ventas_online.infrastructure.ui.WindowUser;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.CartPanel;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.ProductsPanel;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.PurchaseHistoryPanel;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;

import java.awt.*;

import com.proyecto.ventas_online.infrastructure.ui.client.styles.WindowClientStyle;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;

@Getter
public class WindowClient extends javax.swing.JFrame implements WindowUser{
    private Runnable onLogout;
    private final ProductApi productApi;
    private final CategoryApi categoryApi;
    private final CartApi cartApi;
    private final PurchaseApi purchaseApi;

    private final CardLayout cards = new CardLayout();
    private ProductsPanel productsPanel;
    private CartPanel cartPanel;
    private PurchaseHistoryPanel purchasesPanel;

    public WindowClient(Runnable onLogout, ProductApi productApi, CategoryApi categoryApi
            , CartApi cartApi, UserApi userApi, AuthApi authApi, PurchaseApi purchaseApi) {
        this.productApi = productApi;
        this.categoryApi = categoryApi;
        this.cartApi = cartApi;
        this.purchaseApi = purchaseApi;
        
        this.onLogout = onLogout;
        initComponents();
        WindowClientStyle.initStyle(this);

        contentPanel.setPreferredSize(new Dimension(710, 524));
        contentPanel.setLayout(cards);
        productsPanel = new ProductsPanel(productApi, cartApi, categoryApi);
        cartPanel = new CartPanel(productApi, cartApi, purchaseApi, categoryApi);
        purchasesPanel = new PurchaseHistoryPanel(purchaseApi);
        
        contentPanel.add(productsPanel, productsPanel.toString());
        contentPanel.add(cartPanel, cartPanel.toString());
        contentPanel.add(purchasesPanel, purchasesPanel.toString());
        
        UserResponse client = userApi.findById(authApi.getCurrentSession().userId());
        
        labelNameClient.setText("Bienvenido " + client.name() + " " + client.lastname());
        
        showPanel(productsPanel ,"Inicio");
    }

    private <T extends JPanel & Refreshable> void showPanel(T panel, String title) {
        panel.refresh();
        cards.show(contentPanel, panel.toString());

        labelTitle.setText(title);
    }

    @Override
    public void display() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void close() {
        dispose();
        if (onLogout != null) {
            onLogout.run();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgMain = new javax.swing.JPanel();
        contentPanel = new javax.swing.JPanel();
        bgOptions = new javax.swing.JPanel();
        btnInicio = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnCarrito = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnHistorial = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnLogout = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        panelNameClient = new javax.swing.JPanel();
        labelNameClient = new javax.swing.JLabel();
        panelTitle = new javax.swing.JPanel();
        labelTitle = new javax.swing.JLabel();
        panelExtra_1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        bgMain.setBackground(new java.awt.Color(255, 255, 255));
        bgMain.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 750, Short.MAX_VALUE)
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );

        bgMain.add(contentPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 110, 750, 530));

        bgOptions.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnInicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnInicioMouseClicked(evt);
            }
        });

        jLabel1.setText("Inicio");

        javax.swing.GroupLayout btnInicioLayout = new javax.swing.GroupLayout(btnInicio);
        btnInicio.setLayout(btnInicioLayout);
        btnInicioLayout.setHorizontalGroup(
            btnInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnInicioLayout.createSequentialGroup()
                .addContainerGap(59, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52))
        );
        btnInicioLayout.setVerticalGroup(
            btnInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnInicioLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        bgOptions.add(btnInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 160, 50));

        btnCarrito.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCarrito.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCarritoMouseClicked(evt);
            }
        });

        jLabel2.setText("Carrito");

        javax.swing.GroupLayout btnCarritoLayout = new javax.swing.GroupLayout(btnCarrito);
        btnCarrito.setLayout(btnCarritoLayout);
        btnCarritoLayout.setHorizontalGroup(
            btnCarritoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnCarritoLayout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jLabel2)
                .addContainerGap(62, Short.MAX_VALUE))
        );
        btnCarritoLayout.setVerticalGroup(
            btnCarritoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnCarritoLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel2)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        bgOptions.add(btnCarrito, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 160, 50));

        btnHistorial.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnHistorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnHistorialMouseClicked(evt);
            }
        });

        jLabel3.setText("Historial");

        javax.swing.GroupLayout btnHistorialLayout = new javax.swing.GroupLayout(btnHistorial);
        btnHistorial.setLayout(btnHistorialLayout);
        btnHistorialLayout.setHorizontalGroup(
            btnHistorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnHistorialLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jLabel3)
                .addContainerGap(57, Short.MAX_VALUE))
        );
        btnHistorialLayout.setVerticalGroup(
            btnHistorialLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnHistorialLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        bgOptions.add(btnHistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 160, 50));

        btnLogout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLogoutMouseClicked(evt);
            }
        });

        jLabel4.setText("Cerrar Sesión");

        javax.swing.GroupLayout btnLogoutLayout = new javax.swing.GroupLayout(btnLogout);
        btnLogout.setLayout(btnLogoutLayout);
        btnLogoutLayout.setHorizontalGroup(
            btnLogoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnLogoutLayout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(38, 38, 38))
        );
        btnLogoutLayout.setVerticalGroup(
            btnLogoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, btnLogoutLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(14, 14, 14))
        );

        bgOptions.add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 160, -1));

        bgMain.add(bgOptions, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 330, -1, 350));

        labelNameClient.setText("jLabel1");

        javax.swing.GroupLayout panelNameClientLayout = new javax.swing.GroupLayout(panelNameClient);
        panelNameClient.setLayout(panelNameClientLayout);
        panelNameClientLayout.setHorizontalGroup(
            panelNameClientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNameClientLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(labelNameClient, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(99, Short.MAX_VALUE))
        );
        panelNameClientLayout.setVerticalGroup(
            panelNameClientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelNameClientLayout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addComponent(labelNameClient)
                .addGap(19, 19, 19))
        );

        bgMain.add(panelNameClient, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, -20, 660, 80));

        labelTitle.setText("jLabel1");

        javax.swing.GroupLayout panelTitleLayout = new javax.swing.GroupLayout(panelTitle);
        panelTitle.setLayout(panelTitleLayout);
        panelTitleLayout.setHorizontalGroup(
            panelTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTitleLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(labelTitle)
                .addContainerGap(200, Short.MAX_VALUE))
        );
        panelTitleLayout.setVerticalGroup(
            panelTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTitleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        bgMain.add(panelTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, 260, 70));

        javax.swing.GroupLayout panelExtra_1Layout = new javax.swing.GroupLayout(panelExtra_1);
        panelExtra_1.setLayout(panelExtra_1Layout);
        panelExtra_1Layout.setHorizontalGroup(
            panelExtra_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 140, Short.MAX_VALUE)
        );
        panelExtra_1Layout.setVerticalGroup(
            panelExtra_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        bgMain.add(panelExtra_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 300, 140, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bgMain, javax.swing.GroupLayout.PREFERRED_SIZE, 1005, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(bgMain, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        System.exit(0);
    }//GEN-LAST:event_formWindowClosing

    private void btnInicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInicioMouseClicked
        showPanel(productsPanel, "Inicio");
    }//GEN-LAST:event_btnInicioMouseClicked

    private void btnCarritoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCarritoMouseClicked
        showPanel(cartPanel, "Carrito");
    }//GEN-LAST:event_btnCarritoMouseClicked

    private void btnHistorialMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnHistorialMouseClicked
        showPanel(purchasesPanel, "Historial");
    }//GEN-LAST:event_btnHistorialMouseClicked

    private void btnLogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseClicked
        close();
    }//GEN-LAST:event_btnLogoutMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bgMain;
    private javax.swing.JPanel bgOptions;
    private javax.swing.JPanel btnCarrito;
    private javax.swing.JPanel btnHistorial;
    private javax.swing.JPanel btnInicio;
    private javax.swing.JPanel btnLogout;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel labelNameClient;
    private javax.swing.JLabel labelTitle;
    private javax.swing.JPanel panelExtra_1;
    private javax.swing.JPanel panelNameClient;
    private javax.swing.JPanel panelTitle;
    // End of variables declaration//GEN-END:variables
}
