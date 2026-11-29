package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseItemResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class SaleDetailDialog extends JDialog {

    public SaleDetailDialog(Window owner, SaleResponse sale, String clientName) {
        super(owner, "Detalle de la venta", ModalityType.APPLICATION_MODAL);
        PurchaseResponse p = sale.purchase();

        JPanel info = new JPanel(new GridBagLayout());
        info.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));
        addRow(info, 0, "ID de compra", p.idPurchase().toString());
        addRow(info, 1, "ID de transacción", p.transactionId() == null ? "—" : p.transactionId());
        addRow(info, 2, "Cliente", clientName);
        addRow(info, 3, "ID del cliente", sale.idClient().toString());
        addRow(info, 4, "Fecha", SaleText.date(p.createdAt()));
        addRow(info, 5, "Método de pago", SaleText.method(p.paymentMethod()));
        addRow(info, 6, "Estado", SaleText.status(p.status()));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Producto", "Cant.", "P. unitario", "Subtotal"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        for (PurchaseItemResponse item : p.items()) {
            model.addRow(new Object[]{
                item.productName(), item.quantity(),
                SaleText.money(item.unitPrice()), SaleText.money(item.subtotal())});
        }
        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(520, 150));

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 8, 20));
        center.add(scroll, BorderLayout.CENTER);

        JLabel total = new JLabel("Total: " + SaleText.money(p.total()));
        total.setFont(total.getFont().deriveFont(Font.BOLD, 16f));
        JButton close = new JButton("Cerrar");
        close.addActionListener(e -> dispose());

        JPanel footer = new JPanel(new BorderLayout(12, 0));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 20, 16, 20));
        footer.add(total, BorderLayout.WEST);
        footer.add(close, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(info, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void addRow(JPanel panel, int row, String label, String value) {
        GridBagConstraints left = new GridBagConstraints();
        left.gridx = 0; left.gridy = row;
        left.anchor = GridBagConstraints.WEST;
        left.insets = new Insets(2, 0, 2, 16);
        JLabel key = new JLabel(label + ":");
        key.setFont(key.getFont().deriveFont(Font.BOLD));
        panel.add(key, left);

        GridBagConstraints right = new GridBagConstraints();
        right.gridx = 1; right.gridy = row;
        right.weightx = 1;
        right.fill = GridBagConstraints.HORIZONTAL;
        JTextField field = new JTextField(value);
        field.setEditable(false);
        field.setBorder(null);
        field.setOpaque(false);
        panel.add(field, right);
    }
}
