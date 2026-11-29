package com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.yape;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.out.payment.yape.dto.YapeInput;
import com.proyecto.ventas_online.infrastructure.dto.purchase.CheckoutResultResponse;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.Payable;
import javax.swing.JOptionPane;

public class PayWithYapePanel extends javax.swing.JPanel implements Payable{
    private final PurchaseApi purchaseApi;
    
    public PayWithYapePanel(PurchaseApi purchaseApi) {
        initComponents();
        this.purchaseApi = purchaseApi;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        txtNumberPhone = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        jLabel2.setText("jLabel2");

        jPasswordField1.setText("jPasswordField1");

        jLabel1.setText("Numero de telefono:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtNumberPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumberPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
        );
    }// </editor-fold>//GEN-END:initComponents
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField txtNumberPhone;
    // End of variables declaration//GEN-END:variables

    @Override
    public boolean pay() {
        try{
            YapeInput input = new YapeInput(txtNumberPhone.getText());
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
        if (!txtNumberPhone.getText().matches("9[0-9]{8}")){
            JOptionPane.showMessageDialog(this, "Por favor, completa los campos correctamente",
                    "Campos no validos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
