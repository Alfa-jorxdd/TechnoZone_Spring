package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.UserApi;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.SaleResponse;
import com.proyecto.ventas_online.infrastructure.dto.user.UserResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles.SalesManagementPanelStyle;
import jakarta.validation.ConstraintViolationException;
import lombok.Getter;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

@Getter
public class SalesManagementPanel extends javax.swing.JPanel implements Refreshable {

    private final PurchaseApi purchaseApi;
    private final UserApi userApi;

    private List<SaleResponse> allSales = new ArrayList<>();
    private List<SaleResponse> displayedSales = new ArrayList<>();   // lo que se ve ahora en la tabla
    private Map<UUID, String> clientNames = new HashMap<>();
    private boolean descending = false;

    public SalesManagementPanel(PurchaseApi purchaseApi, UserApi userApi) {
        initComponents();
        SalesManagementPanelStyle.initStyle(this);

        this.purchaseApi = purchaseApi;
        this.userApi = userApi;

        String[] columns = {"Ninguno", "TX ID", "Cliente", "Total", "M. Pago", "Fecha", "Estado"};
        boxOrder.setModel(new DefaultComboBoxModel<>(columns));
        boxFilter.setModel(new DefaultComboBoxModel<>(columns));

        setupRowMenu();

        btnDirection.addActionListener(e -> {
            descending = !descending;
            btnDirection.setText(descending ? "DESC" : "ASC");
            renderTable();
        });

        boxOrder.addActionListener(e -> renderTable());
        boxFilter.addActionListener(e -> renderTable());

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                renderTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                renderTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                renderTable();
            }
        });
    }
    
    @Override
    public void refresh() {
        loadData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelConteinerForms = new javax.swing.JPanel();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        boxOrder = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        boxFilter = new javax.swing.JComboBox<>();
        btnDirection = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        panelConteinerTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePurchase = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelConteinerForms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        panelConteinerForms.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 170, -1));

        jLabel1.setText("Buscar:");
        panelConteinerForms.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        boxOrder.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "TX ID", "Cliente", "Total", "M. Pago", "Fecha", "Estado" }));
        panelConteinerForms.add(boxOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, 169, -1));

        jLabel2.setText("Ordenar:");
        panelConteinerForms.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 20, -1, -1));

        jLabel3.setText("Filtrar:");
        panelConteinerForms.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 20, -1, -1));

        boxFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "TX ID", "Cliente", "Total", "M. Pago", "Fecha", "Estado" }));
        panelConteinerForms.add(boxFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 40, 155, -1));

        btnDirection.setText("ASC");
        panelConteinerForms.add(btnDirection, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 40, -1, -1));

        btnClear.setText("Limpiar");
        btnClear.addActionListener(this::btnClearActionPerformed);
        panelConteinerForms.add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 40, 88, -1));

        add(panelConteinerForms, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 10, 840, 70));

        tablePurchase.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "TX ID ", "Cliente", "Total", "M. Pago", "Fecha", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePurchase.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePurchaseMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePurchase);
        if (tablePurchase.getColumnModel().getColumnCount() > 0) {
            tablePurchase.getColumnModel().getColumn(0).setResizable(false);
            tablePurchase.getColumnModel().getColumn(1).setResizable(false);
            tablePurchase.getColumnModel().getColumn(2).setResizable(false);
            tablePurchase.getColumnModel().getColumn(3).setResizable(false);
            tablePurchase.getColumnModel().getColumn(4).setResizable(false);
            tablePurchase.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout panelConteinerTableLayout = new javax.swing.GroupLayout(panelConteinerTable);
        panelConteinerTable.setLayout(panelConteinerTableLayout);
        panelConteinerTableLayout.setHorizontalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConteinerTableLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 779, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        panelConteinerTableLayout.setVerticalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelConteinerTableLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        add(panelConteinerTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 820, 460));
    }// </editor-fold>//GEN-END:initComponents

    private record LoadedData(List<SaleResponse> sales, List<UserResponse> users) {

    }

    public void loadData() {
        tablePurchase.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<LoadedData, Void>() {
            @Override
            protected LoadedData doInBackground() {
                return new LoadedData(purchaseApi.findAll(), userApi.findAll());
            }

            @Override
            protected void done() {
                try {
                    LoadedData data = get();
                    allSales = data.sales();
                    clientNames = data.users().stream().collect(Collectors.toMap(
                            UserResponse::id, u -> u.name() + " " + u.lastname()));
                    renderTable();
                } catch (Exception e) {
                    handleLoadError(e);
                } finally {
                    tablePurchase.setCursor(Cursor.getDefaultCursor());
                }
            }
        }.execute();
    }

    private void handleLoadError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String message = (cause instanceof DomainException || cause instanceof ConstraintViolationException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, message, "No se pudo completar la operación", JOptionPane.WARNING_MESSAGE);
    }

    public void renderTable() {
        List<SaleResponse> list = applyFilterAndSearch();
        applySorting(list);
        displayedSales = list;

        DefaultTableModel model = (DefaultTableModel) tablePurchase.getModel();
        model.setRowCount(0);
        for (SaleResponse s : list) {
            model.addRow(toTableRow(s));
        }
    }

    // ---------- textos que ve el admin ----------
    private String clientName(SaleResponse s) {
        return clientNames.getOrDefault(s.idClient(), "Usuario eliminado");
    }

    private String txId(SaleResponse s) {
        String tx = s.purchase().transactionId();
        return tx == null ? "—" : tx;
    }

    private Object[] toTableRow(SaleResponse s) {
        PurchaseResponse p = s.purchase();
        return new Object[]{
            txId(s),
            clientName(s),
            SaleText.money(p.total()),
            SaleText.method(p.paymentMethod()),
            SaleText.date(p.createdAt()),
            SaleText.status(p.status())
        };
    }

// ---------- filtro y orden ----------
    private List<SaleResponse> applyFilterAndSearch() {
        String field = boxFilter.getSelectedItem().toString();
        String query = txtSearch.getText().trim().toLowerCase();

        if (query.isEmpty()) {
            return new ArrayList<>(allSales);
        }
        return allSales.stream()
                .filter(s -> matchesField(s, field, query))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private boolean matchesField(SaleResponse s, String field, String query) {
        PurchaseResponse p = s.purchase();
        return switch (field) {
            case "TX ID" ->
                txId(s).toLowerCase().contains(query);
            case "Cliente" ->
                clientName(s).toLowerCase().contains(query);
            case "Total" ->
                p.total().toPlainString().contains(query);
            case "M. Pago" ->
                SaleText.method(p.paymentMethod()).toLowerCase().contains(query);
            case "Fecha" ->
                SaleText.date(p.createdAt()).contains(query);
            case "Estado" ->
                SaleText.status(p.status()).toLowerCase().contains(query);
            default ->
                txId(s).toLowerCase().contains(query)
                || clientName(s).toLowerCase().contains(query)
                || SaleText.method(p.paymentMethod()).toLowerCase().contains(query)
                || SaleText.status(p.status()).toLowerCase().contains(query);
        };
    }

    private void applySorting(List<SaleResponse> list) {
        String criteria = boxOrder.getSelectedItem().toString();

        if ("Ninguno".equals(criteria)) {
            if (descending) {
                Collections.reverse(list);
            }
            return;
        }
        Comparator<SaleResponse> comparator = buildComparator(criteria);
        list.sort(descending ? comparator.reversed() : comparator);
    }

    private Comparator<SaleResponse> buildComparator(String criteria) {
        return switch (criteria) {
            case "TX ID" ->
                Comparator.comparing(this::txId, String.CASE_INSENSITIVE_ORDER);
            case "Cliente" ->
                Comparator.comparing(this::clientName, String.CASE_INSENSITIVE_ORDER);
            case "Total" ->
                Comparator.comparing(s -> s.purchase().total());
            case "M. Pago" ->
                Comparator.comparing(s -> SaleText.method(s.purchase().paymentMethod()));
            case "Fecha" ->
                Comparator.comparing(s -> s.purchase().createdAt());
            case "Estado" ->
                Comparator.comparing(s -> SaleText.status(s.purchase().status()));
            default ->
                (a, b) -> 0;
        };
    }

// ---------- detalle de la venta ----------
    private void setupRowMenu() {
        JMenuItem itemDetail = new JMenuItem("Ver detalle");
        itemDetail.addActionListener(e -> showDetail(tablePurchase.getSelectedRow()));

        JPopupMenu menu = new JPopupMenu();
        menu.add(itemDetail);

        tablePurchase.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                showRowMenu(e, menu);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                showRowMenu(e, menu);
            }
        });
    }

    private void showRowMenu(MouseEvent e, JPopupMenu menu) {
        if (!e.isPopupTrigger()) {
            return;
        }
        int row = tablePurchase.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        tablePurchase.setRowSelectionInterval(row, row);
        menu.show(e.getComponent(), e.getX(), e.getY());
    }

// el índice de la fila coincide con displayedSales porque la tabla no tiene sorter propio
    private void showDetail(int row) {
        if (row < 0 || row >= displayedSales.size()) {
            return;
        }
        SaleResponse sale = displayedSales.get(row);
        new SaleDetailDialog(SwingUtilities.getWindowAncestor(this), sale, clientName(sale)).setVisible(true);
    }

    private void tablePurchaseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePurchaseMouseClicked
        if (evt.getClickCount() != 2 || !SwingUtilities.isLeftMouseButton(evt)) {
            return;
        }
        showDetail(tablePurchase.rowAtPoint(evt.getPoint()));
    }//GEN-LAST:event_tablePurchaseMouseClicked

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtSearch.setText("");
        boxOrder.setSelectedIndex(0);
        boxFilter.setSelectedIndex(0);
        descending = false;
        btnDirection.setText("ASC");
        loadData();
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxFilter;
    private javax.swing.JComboBox<String> boxOrder;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDirection;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelConteinerForms;
    private javax.swing.JPanel panelConteinerTable;
    private javax.swing.JTable tablePurchase;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
