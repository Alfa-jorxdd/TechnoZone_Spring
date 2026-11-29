package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.creditCart;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.out.payment.credit_cart.dto.CreditCartInput;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.Payable;
import javax.swing.JOptionPane;

public class PayWithCreditCartPanel extends javax.swing.JPanel implements Payable{
    private final PurchaseApi purchaseApi;
    
    public PayWithCreditCartPanel(PurchaseApi purchaseApi) {
        initComponents();
        this.purchaseApi = purchaseApi;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        txtCountNumber = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();

        jLabel2.setText("jLabel2");

        jPasswordField1.setText("jPasswordField1");

        jLabel1.setText("Numero de cuenta:");

        jLabel3.setText("DNI:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3)
                    .addComponent(jLabel1)
                    .addComponent(txtCountNumber, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                    .addComponent(txtDni))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCountNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField txtCountNumber;
    private javax.swing.JTextField txtDni;
    // End of variables declaration//GEN-END:variables

    @Override
    public boolean pay() {
        try{
            CreditCartInput input = new CreditCartInput(txtCountNumber.getText(), txtDni.getText());
            CheckoutResultResponse response = purchaseApi.checkout(input);
            return true;
           
        } catch(DomainException e){
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Pago fallido", JOptionPane.WARNING_MESSAGE);
            return false;
        } 
    }
    
    @Override
    public boolean validateFields(){
        String numberCount = txtCountNumber.getText();
        String dni =txtDni.getText();
        
        boolean numberCountValidate = !numberCount.isBlank() && numberCount.matches("^[0-9]{10}$");
        boolean dniValidate = !dni.isBlank() && dni.matches("^[0-9]{8}");
        
        if (!numberCountValidate || !dniValidate ){
            JOptionPane.showMessageDialog(this, "Por favor, completa los campos correctamente",
                    "Campos no validos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
