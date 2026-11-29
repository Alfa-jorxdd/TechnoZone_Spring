package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal;

import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.paypal.PayWithPaypalConfirmDialog;
import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.out.payment.paypal.dto.PayPalInput;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.Payable;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class PayWithPaypalPanel extends javax.swing.JPanel implements Payable{
    private final PurchaseApi purchaseApi;

    private PayWithPaypalConfirmDialog confirmPanel;
    
    public PayWithPaypalPanel(PurchaseApi purchaseApi) {
        initComponents();
        this.purchaseApi = purchaseApi;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        txtEmal = new javax.swing.JTextField();
        checkPay = new javax.swing.JRadioButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtPswd = new javax.swing.JPasswordField();

        jLabel2.setText("jLabel2");

        jPasswordField1.setText("jPasswordField1");

        checkPay.setText("Aceptar Términos y Condiciones");

        jLabel1.setText("Correo");

        jLabel3.setText("Contraseña");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(checkPay, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3)
                            .addComponent(jLabel1)
                            .addComponent(txtEmal)
                            .addComponent(txtPswd, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE))))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(5, 5, 5)
                .addComponent(txtEmal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPswd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(checkPay)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents
    
    private boolean showConfirmPanel(CheckoutResultResponse response){
        this.confirmPanel = new PayWithPaypalConfirmDialog(SwingUtilities.getWindowAncestor(this), true, purchaseApi, response);
        this.confirmPanel.setVisible(true);
        
        return confirmPanel.isPaymentCompleted();
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton checkPay;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField txtEmal;
    private javax.swing.JPasswordField txtPswd;
    // End of variables declaration//GEN-END:variables

    @Override
    public boolean pay() {
        try{
            PayPalInput input = new PayPalInput();
            CheckoutResultResponse response = purchaseApi.checkout(input);
            return showConfirmPanel(response);
           
        } catch(DomainException e){
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Pago fallido", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }
    
    @Override
    public boolean validateFields(){
        if (new String(txtPswd.getPassword()).isBlank() &&
                txtEmal.getText().isEmpty() &&
                !checkPay.isSelected()){
            JOptionPane.showMessageDialog(this, "Por favor, completa los campos correctamente",
                    "Campos no validos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
