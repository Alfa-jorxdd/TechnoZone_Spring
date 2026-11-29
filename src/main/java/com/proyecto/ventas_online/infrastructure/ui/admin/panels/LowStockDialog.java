package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.infrastructure.dto.product.ProductResponse;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LowStockDialog extends JDialog {

    public LowStockDialog(Window owner, List<ProductResponse> products, int limit) {

        super(owner, "Productos con stock bajo", ModalityType.APPLICATION_MODAL);

        DefaultTableModel model = new DefaultTableModel(new String[]{"Producto", "Stock", "Precio"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (ProductResponse p : products) {
            Object stock = p.stock() == 0 ? "Agotado" : p.stock();
            model.addRow(new Object[]{p.name(), stock, SaleText.money(p.price())});
        }

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(460, 240));

        JLabel header = new JLabel("Productos con " + limit + " unidades o menos");
        header.setFont(header.getFont().deriveFont(Font.BOLD, 14f));
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));

        JButton close = new JButton("Cerrar");
        close.addActionListener(e -> dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBorder(BorderFactory.createEmptyBorder(8, 20, 12, 20));
        footer.add(close);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        center.add(scroll, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
        setResizable(false);

    }

}
