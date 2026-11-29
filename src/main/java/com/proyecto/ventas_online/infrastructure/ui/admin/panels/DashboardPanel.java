package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.domain.model.PaymentStatus;
import com.proyecto.ventas_online.domain.model.Role;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.ProductApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.UserApi;
import com.proyecto.ventas_online.infrastructure.dto.product.ProductResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;
import com.proyecto.ventas_online.infrastructure.dto.user.UserResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles.DashboardPanelStyle;
import lombok.Getter;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

@Getter
public class DashboardPanel extends javax.swing.JPanel implements Refreshable {

    private static final int LOW_STOCK_LIMIT = 5;
    private static final int MAX_ROWS = 40;

    private final PurchaseApi purchaseApi;
    private final UserApi userApi;
    private final ProductApi productApi;

    private Map<UUID, String> clientNames = new HashMap<>();
    private List<SaleResponse> todaySales = new ArrayList<>();          // lo que muestra la tabla, fila por fila
    private List<ProductResponse> lowStockProducts = new ArrayList<>();

    public DashboardPanel(PurchaseApi purchaseApi, UserApi userApi, ProductApi productApi) {
        initComponents();
        DashboardPanelStyle.initStyle(this);

        this.purchaseApi = purchaseApi;
        this.userApi = userApi;
        this.productApi = productApi;

        setupTableMenu();
        setupLowStockCard();
    }

    @Override
    public void refresh() {
        loadData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        statisticsPanel = new javax.swing.JPanel();
        earningsPanel = new javax.swing.JPanel();
        labelTitleEarrings = new javax.swing.JLabel();
        labelEarnings = new javax.swing.JLabel();
        clientsPanel = new javax.swing.JPanel();
        labelTitleClients = new javax.swing.JLabel();
        labelClients = new javax.swing.JLabel();
        salesPanel = new javax.swing.JPanel();
        labelTitleSales = new javax.swing.JLabel();
        labelSales = new javax.swing.JLabel();
        lowStockPanel = new javax.swing.JPanel();
        labelTitleLowStock = new javax.swing.JLabel();
        labelLowStock = new javax.swing.JLabel();
        tablePanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableSales = new javax.swing.JTable();
        labelTitileCurrentSales = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(845, 540));

        statisticsPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        earningsPanel.setBackground(new java.awt.Color(204, 204, 204));

        labelTitleEarrings.setText("Ingresos totales");

        labelEarnings.setText("$/ 0.0");

        javax.swing.GroupLayout earningsPanelLayout = new javax.swing.GroupLayout(earningsPanel);
        earningsPanel.setLayout(earningsPanelLayout);
        earningsPanelLayout.setHorizontalGroup(
            earningsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(earningsPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(earningsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(labelEarnings, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE)
                    .addComponent(labelTitleEarrings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        earningsPanelLayout.setVerticalGroup(
            earningsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(earningsPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(labelTitleEarrings)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelEarnings, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        statisticsPanel.add(earningsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 35, 330, 110));

        clientsPanel.setBackground(new java.awt.Color(204, 204, 204));

        labelTitleClients.setText("Clientes");

        labelClients.setText("0");

        javax.swing.GroupLayout clientsPanelLayout = new javax.swing.GroupLayout(clientsPanel);
        clientsPanel.setLayout(clientsPanelLayout);
        clientsPanelLayout.setHorizontalGroup(
            clientsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clientsPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(clientsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitleClients, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelClients, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        clientsPanelLayout.setVerticalGroup(
            clientsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clientsPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(labelTitleClients)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelClients, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        statisticsPanel.add(clientsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 150, -1));

        salesPanel.setBackground(new java.awt.Color(204, 204, 204));

        labelTitleSales.setText("Ventas");

        labelSales.setText("0");

        javax.swing.GroupLayout salesPanelLayout = new javax.swing.GroupLayout(salesPanel);
        salesPanel.setLayout(salesPanelLayout);
        salesPanelLayout.setHorizontalGroup(
            salesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(salesPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(salesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelSales, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelTitleSales))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        salesPanelLayout.setVerticalGroup(
            salesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(salesPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(labelTitleSales)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSales, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        statisticsPanel.add(salesPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 170, 150, -1));

        lowStockPanel.setBackground(new java.awt.Color(204, 204, 204));

        labelTitleLowStock.setText("Stock bajo");

        labelLowStock.setText("0 productos");

        javax.swing.GroupLayout lowStockPanelLayout = new javax.swing.GroupLayout(lowStockPanel);
        lowStockPanel.setLayout(lowStockPanelLayout);
        lowStockPanelLayout.setHorizontalGroup(
            lowStockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lowStockPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(lowStockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitleLowStock)
                    .addComponent(labelLowStock, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        lowStockPanelLayout.setVerticalGroup(
            lowStockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lowStockPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(labelTitleLowStock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelLowStock, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        statisticsPanel.add(lowStockPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 330, 130));

        tableSales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "TX ID", "Cliente", "Total", "M. Pago"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableSales);
        if (tableSales.getColumnModel().getColumnCount() > 0) {
            tableSales.getColumnModel().getColumn(0).setResizable(false);
            tableSales.getColumnModel().getColumn(1).setResizable(false);
            tableSales.getColumnModel().getColumn(2).setResizable(false);
            tableSales.getColumnModel().getColumn(3).setResizable(false);
        }

        labelTitileCurrentSales.setText("Ventas de hoy");

        javax.swing.GroupLayout tablePanelLayout = new javax.swing.GroupLayout(tablePanel);
        tablePanel.setLayout(tablePanelLayout);
        tablePanelLayout.setHorizontalGroup(
            tablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tablePanelLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(tablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitileCurrentSales, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );
        tablePanelLayout.setVerticalGroup(
            tablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tablePanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(labelTitileCurrentSales, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(statisticsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(tablePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(statisticsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tablePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
    }// </editor-fold>//GEN-END:initComponents
    
    private record LoadedData(List<SaleResponse> sales, List<UserResponse> users, List<ProductResponse> products) {

    }

    private void loadData() {
        tableSales.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<LoadedData, Void>() {
            @Override
            protected LoadedData doInBackground() {
                return new LoadedData(purchaseApi.findAll(), userApi.findAll(), productApi.findAll());
            }

            @Override
            protected void done() {
                try {
                    showData(get());
                } catch (Exception e) {
                    handleLoadError(e);
                } finally {
                    tableSales.setCursor(Cursor.getDefaultCursor());
                }
            }
        }.execute();
    }

    private void showData(LoadedData data) {
        clientNames = data.users().stream()
                .collect(Collectors.toMap(UserResponse::id, u -> u.name() + " " + u.lastname()));

        List<SaleResponse> paid = data.sales().stream()
                .filter(s -> s.purchase().status() == PaymentStatus.COMPLETED)
                .toList();

        // 1. ingresos: suma de todas las ventas pagadas
        BigDecimal earnings = paid.stream()
                .map(s -> s.purchase().total())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 2. ventas de hoy, la más reciente primero
        LocalDate today = LocalDate.now();
        List<SaleResponse> paidToday = paid.stream()
                .filter(s -> s.purchase().createdAt().toLocalDate().equals(today))
                .sorted(Comparator.comparing((SaleResponse s) -> s.purchase().createdAt()).reversed())
                .toList();
        todaySales = paidToday.stream().limit(MAX_ROWS).toList();

        // 3. clientes registrados (sin admins)
        long clients = data.users().stream().filter(u -> u.role() == Role.CLIENT).count();

        // 4. stock bajo: los más críticos primero
        lowStockProducts = data.products().stream()
                .filter(p -> p.stock() <= LOW_STOCK_LIMIT)
                .sorted(Comparator.comparing(ProductResponse::stock))
                .toList();

        labelEarnings.setText(SaleText.money(earnings));
        labelClients.setText(String.valueOf(clients));
        labelSales.setText(String.valueOf(paidToday.size()));
        labelLowStock.setText(lowStockProducts.size() == 1
                ? "1 producto" : lowStockProducts.size() + " productos");

        renderTable();
    }

    private void renderTable() {
        DefaultTableModel model = (DefaultTableModel) tableSales.getModel();
        model.setRowCount(0);
        for (SaleResponse s : todaySales) {
            model.addRow(toTableRow(s));
        }
    }

    private Object[] toTableRow(SaleResponse s) {
        PurchaseResponse p = s.purchase();
        String tx = p.transactionId() == null ? "—" : p.transactionId();
        return new Object[]{tx, clientName(s), SaleText.money(p.total()), SaleText.method(p.paymentMethod())};
    }

    private String clientName(SaleResponse s) {
        return clientNames.getOrDefault(s.idClient(), "Usuario eliminado");
    }

    private void handleLoadError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String msg = (cause instanceof DomainException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, msg);
    }

    private void setupTableMenu() {
        JMenuItem itemDetail = new JMenuItem("Ver detalle");
        itemDetail.addActionListener(e -> showSaleDetail(tableSales.getSelectedRow()));

        JPopupMenu menu = new JPopupMenu();
        menu.add(itemDetail);

        tableSales.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                onTableMouse(e, menu);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                onTableMouse(e, menu);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                    showSaleDetail(tableSales.rowAtPoint(e.getPoint()));
                }
            }
        });
    }

    private void onTableMouse(MouseEvent e, JPopupMenu menu) {
        if (!e.isPopupTrigger()) {
            return;
        }
        int row = tableSales.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        tableSales.setRowSelectionInterval(row, row);
        menu.show(e.getComponent(), e.getX(), e.getY());
    }

// la fila coincide con todaySales porque la tabla no tiene ordenamiento propio
    private void showSaleDetail(int row) {
        if (row < 0 || row >= todaySales.size()) {
            return;
        }
        SaleResponse sale = todaySales.get(row);
        new SaleDetailDialog(SwingUtilities.getWindowAncestor(this), sale, clientName(sale)).setVisible(true);
    }

    private void setupLowStockCard() {
        lowStockPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lowStockPanel.setToolTipText("Clic para ver los productos");

        lowStockPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (lowStockProducts.isEmpty()) {
                    JOptionPane.showMessageDialog(DashboardPanel.this,
                            "No hay productos con stock bajo", "Stock", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                new LowStockDialog(SwingUtilities.getWindowAncestor(DashboardPanel.this),
                        lowStockProducts, LOW_STOCK_LIMIT).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel clientsPanel;
    private javax.swing.JPanel earningsPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelClients;
    private javax.swing.JLabel labelEarnings;
    private javax.swing.JLabel labelLowStock;
    private javax.swing.JLabel labelSales;
    private javax.swing.JLabel labelTitileCurrentSales;
    private javax.swing.JLabel labelTitleClients;
    private javax.swing.JLabel labelTitleEarrings;
    private javax.swing.JLabel labelTitleLowStock;
    private javax.swing.JLabel labelTitleSales;
    private javax.swing.JPanel lowStockPanel;
    private javax.swing.JPanel salesPanel;
    private javax.swing.JPanel statisticsPanel;
    private javax.swing.JPanel tablePanel;
    private javax.swing.JTable tableSales;
    // End of variables declaration//GEN-END:variables
}
