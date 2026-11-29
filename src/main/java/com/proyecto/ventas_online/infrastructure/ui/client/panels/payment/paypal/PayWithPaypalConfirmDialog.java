package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import java.awt.Desktop;
import java.awt.Window;
import java.net.URI;
import javax.swing.JOptionPane;
import java.awt.Dialog;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal.styles.PayWithPaypalConfirmDialogStyle;
import lombok.Getter;

@Getter
public class PayWithPaypalConfirmDialog extends javax.swing.JDialog {

    private final PurchaseApi purchaseApi;
    private final CheckoutResultResponse checkoutResponse;
    private boolean paymentCompleted = false;

    public PayWithPaypalConfirmDialog(Window parent, boolean modal, PurchaseApi purchaseApi, CheckoutResultResponse checkoutResponse) {
        super(parent, modal ? Dialog.ModalityType.APPLICATION_MODAL : Dialog.ModalityType.MODELESS);
        initComponents();
        PayWithPaypalConfirmDialogStyle.initStyle(this);

        this.checkoutResponse = checkoutResponse;
        this.labelOrderId.setText(checkoutResponse.purchase().transactionId());
        this.purchaseApi = purchaseApi;

        this.setLocationRelativeTo(null);
        this.btnConfirm.setEnabled(false);
        this.checkConfirm.setEnabled(false);
        
        
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { cancelPurchase(); }
        });
    }

    public boolean isPaymentCompleted() {
        return paymentCompleted;
    }

    private void showWebPage() {
        String url = checkoutResponse.approvalUrl();

        try {
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();

                if (desktop.isSupported(Desktop.Action.BROWSE)) {
                    desktop.browse(URI.create(url));
                    return;
                }
            }
            String os = System.getProperty("os.name").toLowerCase();

            if (os.contains("win")) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url).start();

            } else if (os.contains("linux")) {
                new ProcessBuilder("xdg-open", url).start();

            } else if (os.contains("mac")) {
                new ProcessBuilder("open", url).start();

            } else {
                throw new UnsupportedOperationException(
                        "Sistema operativo no compatible: " + os
                );
            }

        } catch (IOException | UnsupportedOperationException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo abrir PayPal: " + e.getMessage(),
                    "Error al abrir navegador",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    }

    private void confirmPurchase() {
        try {
            purchaseApi.confirm(checkoutResponse.purchase().transactionId());

            paymentCompleted = true;

            JOptionPane.showMessageDialog(this, "Pago completado",
                    "Se ha completado el pago con éxito", JOptionPane.WARNING_MESSAGE);
            this.dispose();
        } catch (DomainException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error al confirmar", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void changeEnabledBtnConfirm() {
        if (checkConfirm.isSelected()) {
            this.btnConfirm.setEnabled(true);
        } else {
            this.btnConfirm.setEnabled(false);
        }
    }
    
    private void cancelPurchase() {
        try {
            purchaseApi.cancel(checkoutResponse.purchase().idPurchase());
            paymentCompleted = false;
        } catch (DomainException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error al cancelar", JOptionPane.WARNING_MESSAGE);
        }
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        panelBgTitle = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        labelOrderId = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnContinueToPaypal = new javax.swing.JButton();
        btnConfirm = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        checkConfirm = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabel1.setText("Pago pendiente de aprobación");

        labelOrderId.setText("Orden de Paypal: ");

        javax.swing.GroupLayout panelBgTitleLayout = new javax.swing.GroupLayout(panelBgTitle);
        panelBgTitle.setLayout(panelBgTitleLayout);
        panelBgTitleLayout.setHorizontalGroup(
            panelBgTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBgTitleLayout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(panelBgTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(labelOrderId, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBgTitleLayout.setVerticalGroup(
            panelBgTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBgTitleLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelOrderId)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jLabel2.setText("Por favor, confirme su compra para finalizar");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addContainerGap(83, Short.MAX_VALUE))
        );

        btnContinueToPaypal.setText("Continuar a Paypal");
        btnContinueToPaypal.addActionListener(this::btnContinueToPaypalActionPerformed);

        btnConfirm.setText("Confirmar Pago");
        btnConfirm.addActionListener(this::btnConfirmActionPerformed);

        btnCancel.setText("Cancelar");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        checkConfirm.setText("He confirmado el pago");
        checkConfirm.addActionListener(this::checkConfirmActionPerformed);

        jLabel3.setText("Se abrirá tu navegador predeterminado para continuar");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(checkConfirm)
                    .addComponent(btnCancel)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnContinueToPaypal, javax.swing.GroupLayout.DEFAULT_SIZE, 457, Short.MAX_VALUE)
                        .addComponent(btnConfirm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnContinueToPaypal)
                .addGap(36, 36, 36)
                .addComponent(btnConfirm)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(checkConfirm)
                .addGap(12, 12, 12)
                .addComponent(btnCancel)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBgTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(panelBgTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnContinueToPaypalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContinueToPaypalActionPerformed
        showWebPage();
        checkConfirm.setEnabled(true);
    }//GEN-LAST:event_btnContinueToPaypalActionPerformed

    private void btnConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmActionPerformed
        confirmPurchase();
    }//GEN-LAST:event_btnConfirmActionPerformed

    private void checkConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkConfirmActionPerformed
        changeEnabledBtnConfirm();
    }//GEN-LAST:event_checkConfirmActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
         cancelPurchase();
    }//GEN-LAST:event_btnCancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnConfirm;
    private javax.swing.JButton btnContinueToPaypal;
    private javax.swing.JRadioButton checkConfirm;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel labelOrderId;
    private javax.swing.JPanel panelBgTitle;
    // End of variables declaration//GEN-END:variables
}
