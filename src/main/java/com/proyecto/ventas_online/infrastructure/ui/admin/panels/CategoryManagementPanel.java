package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CategoryApi;
import com.proyecto.ventas_online.infrastructure.dto.category.CategoryResponse;
import com.proyecto.ventas_online.infrastructure.dto.category.CreateCategoryRequest;
import com.proyecto.ventas_online.infrastructure.dto.category.UpdateCategoryRequest;
import com.proyecto.ventas_online.infrastructure.dto.user.UserResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles.CategoryManagementPanelStyle;
import jakarta.validation.ConstraintViolationException;
import lombok.Getter;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

@Getter
public class CategoryManagementPanel extends javax.swing.JPanel implements Refreshable {

    private final CategoryApi categoryApi;

    private List<CategoryResponse> allCategories = new ArrayList<>();
    private boolean descending = false;
    private UUID editingId;

    public CategoryManagementPanel(CategoryApi categoryApi) {
        initComponents();
        CategoryManagementPanelStyle.initStyle(this);

        btnUpdate.setEnabled(false);

        this.categoryApi = categoryApi;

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
        txtName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        panelConteinerTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableCategories = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelConteinerForms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        panelConteinerForms.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 170, -1));

        jLabel1.setText("Buscar:");
        panelConteinerForms.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        boxOrder.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre" }));
        panelConteinerForms.add(boxOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 169, -1));

        jLabel2.setText("Ordenar:");
        panelConteinerForms.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, -1, -1));

        jLabel3.setText("Filtrar:");
        panelConteinerForms.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 80, -1, -1));

        boxFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre" }));
        panelConteinerForms.add(boxFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 100, 155, -1));

        btnDirection.setText("ASC");
        panelConteinerForms.add(btnDirection, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 100, -1, -1));
        panelConteinerForms.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 148, -1));

        jLabel4.setText("Nombre:");
        panelConteinerForms.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        btnAdd.setText("Agregar");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        panelConteinerForms.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 100, 88, -1));

        btnUpdate.setText("Actualizar");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        panelConteinerForms.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 70, -1, -1));

        btnClear.setText("Limpiar");
        btnClear.addActionListener(this::btnClearActionPerformed);
        panelConteinerForms.add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 30, 88, -1));

        add(panelConteinerForms, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 850, 130));

        tableCategories.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "ID", "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableCategories.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableCategoriesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableCategories);
        if (tableCategories.getColumnModel().getColumnCount() > 0) {
            tableCategories.getColumnModel().getColumn(0).setResizable(false);
            tableCategories.getColumnModel().getColumn(1).setResizable(false);
        }

        javax.swing.GroupLayout panelConteinerTableLayout = new javax.swing.GroupLayout(panelConteinerTable);
        panelConteinerTable.setLayout(panelConteinerTableLayout);
        panelConteinerTableLayout.setHorizontalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelConteinerTableLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 795, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        panelConteinerTableLayout.setVerticalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConteinerTableLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        add(panelConteinerTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 140, 820, 400));
    }// </editor-fold>//GEN-END:initComponents

    public void loadData() {
        tableCategories.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<List<CategoryResponse>, Void>() {
            @Override
            protected List<CategoryResponse> doInBackground() {
                return categoryApi.findAll();
            }

            @Override
            protected void done() {
                try {
                    allCategories = get();
                    renderTable();
                } catch (Exception e) {
                    handleLoadError(e);
                } finally {
                    tableCategories.setCursor(Cursor.getDefaultCursor());
                }
            }
        }.execute();
    }

    public void renderTable() {
        List<CategoryResponse> list = applyFilterAndSearch();
        applySorting(list);

        DefaultTableModel model = (DefaultTableModel) tableCategories.getModel();
        model.setRowCount(0);
        for (CategoryResponse c : list) {
            model.addRow(toTableRow(c));
        }
    }

    private List<CategoryResponse> applyFilterAndSearch() {
        String field = boxFilter.getSelectedItem().toString();
        String query = txtSearch.getText().trim().toLowerCase();

        if (query.isEmpty()) {
            return new ArrayList<>(allCategories);
        }
        return allCategories.stream()
                .filter(c -> matchesField(c, field, query))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private boolean matchesField(CategoryResponse c, String field, String query) {
        return switch (field) {
            case "ID" ->
                c.id().toString().toLowerCase().contains(query);
            default ->
                c.name().toLowerCase().contains(query);   // "Nombre" y "Ninguno"
        };
    }

    private void applySorting(List<CategoryResponse> list) {
        String criteria = boxOrder.getSelectedItem().toString();

        if ("Ninguno".equals(criteria)) {
            if (descending) {
                Collections.reverse(list);
            }
            return;
        }
        Comparator<CategoryResponse> comparator = buildComparator(criteria);
        list.sort(descending ? comparator.reversed() : comparator);
    }

    private Comparator<CategoryResponse> buildComparator(String criteria) {
        return switch (criteria) {
            case "ID" ->
                Comparator.comparing(CategoryResponse::id);
            case "Nombre" ->
                Comparator.comparing(c -> c.name().toLowerCase());
            default ->
                (a, b) -> 0;
        };
    }

    private Object[] toTableRow(CategoryResponse c) {
        return new Object[]{c.id(), c.name()};
    }

    private String validateForm() {
        String name = txtName.getText().trim();
        if (name.isBlank()) {
            return "El nombre es obligatorio";
        }
        if (name.length() > 50) {
            return "El nombre no puede superar los 50 caracteres";
        }
        return null;
    }

    private void addCategory() {
        String error = validateForm();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CreateCategoryRequest request = new CreateCategoryRequest(txtName.getText().trim());
        btnAdd.setEnabled(false);

        new SwingWorker<CategoryResponse, Void>() {
            @Override
            protected CategoryResponse doInBackground() {
                return categoryApi.create(request);
            }

            @Override
            protected void done() {
                try {
                    CategoryResponse created = get();
                    clearForm();
                    loadData();
                    JOptionPane.showMessageDialog(CategoryManagementPanel.this,
                            "Categoría agregada: " + created.name(),
                            "Categorías", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    handleSaveError(e);
                } finally {
                    btnAdd.setEnabled(true);
                }
            }
        }.execute();
    }

    private void updateCategory() {
        if (editingId == null) {
            return;
        }

        String error = validateForm();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UpdateCategoryRequest request = new UpdateCategoryRequest(editingId, txtName.getText().trim());
        btnUpdate.setEnabled(false);

        new SwingWorker<CategoryResponse, Void>() {
            @Override
            protected CategoryResponse doInBackground() {
                return categoryApi.update(request);
            }

            @Override
            protected void done() {
                try {
                    CategoryResponse updated = get();
                    clearForm();
                    loadData();
                    JOptionPane.showMessageDialog(CategoryManagementPanel.this,
                            "Categoría actualizada: " + updated.name(),
                            "Categorías", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    btnUpdate.setEnabled(true);      // sigue editando: puede corregir y reintentar
                    handleSaveError(e);
                }
            }
        }.execute();
    }

    private void startEditing(UUID id) {
        allCategories.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .ifPresent(this::fillForm);
    }

    private void fillForm(CategoryResponse c) {
        editingId = c.id();
        txtName.setText(c.name());
        setEditing(true);
    }

    private void clearForm() {
        txtName.setText("");
        editingId = null;
        setEditing(false);
    }

    private void setEditing(boolean editing) {
        btnUpdate.setEnabled(editing);
        btnAdd.setEnabled(!editing);
    }

    private void handleSaveError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String message = (cause instanceof DomainException || cause instanceof ConstraintViolationException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, message, "No se pudo completar la operación", JOptionPane.WARNING_MESSAGE);
    }

    private Object[] toTableRow(UserResponse u) {
        return new Object[]{u.id(), u.name(), u.lastname(), u.email(), u.role()};
    }

    private void handleLoadError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String msg = (cause instanceof DomainException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, msg);
    }

// Pide la contraseña de QUIEN HACE EL CAMBIO. Devuelve null si cancela.
    private String askAdminPassword() {
        JPasswordField field = new JPasswordField();
        int answer = JOptionPane.showConfirmDialog(this,
                new Object[]{"Para cambiar la contraseña, confirma TU contraseña:", field},
                "Confirmar identidad", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (answer != JOptionPane.OK_OPTION) {
            return null;
        }
        return new String(field.getPassword());
    }

// ---------- menú contextual y eliminar ----------
    private void setupRowMenu() {
        JMenuItem itemEdit = new JMenuItem("Editar");
        JMenuItem itemDelete = new JMenuItem("Eliminar");

        itemEdit.addActionListener(e -> {
            UUID id = selectedCategoryId();
            if (id != null) {
                startEditing(id);
            }
        });
        itemDelete.addActionListener(e -> deleteSelectedCategory());

        JPopupMenu menu = new JPopupMenu();
        menu.add(itemEdit);
        menu.add(itemDelete);

        tableCategories.addMouseListener(new MouseAdapter() {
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

    private void deleteSelectedCategory() {
        UUID id = selectedCategoryId();
        if (id == null) {
            return;
        }

        String name = String.valueOf(tableCategories.getValueAt(tableCategories.getSelectedRow(), 1));
        int answer = JOptionPane.showConfirmDialog(this,
                "¿Eliminar la categoría «" + name + "»?",
                "Eliminar categoría", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                categoryApi.delete(id);      // si tiene productos, lanza CategoryInUseException
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    if (id.equals(editingId)) {
                        clearForm();
                    }
                    loadData();
                } catch (Exception e) {
                    handleSaveError(e);      // muestra "No se puede eliminar la categoría «X»: tiene N productos..."
                    loadData();
                }
            }
        }.execute();
    }

    private UUID selectedCategoryId() {
        int row = tableCategories.getSelectedRow();
        return row < 0 ? null : (UUID) tableCategories.getValueAt(row, 0);
    }

    private void showRowMenu(MouseEvent e, JPopupMenu menu) {
        if (!e.isPopupTrigger()) {
            return;
        }
        int row = tableCategories.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        tableCategories.setRowSelectionInterval(row, row);
        menu.show(e.getComponent(), e.getX(), e.getY());
    }

    private void tableCategoriesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableCategoriesMouseClicked
        if (evt.getClickCount() != 2 || !SwingUtilities.isLeftMouseButton(evt)) {
            return;
        }
        int row = tableCategories.rowAtPoint(evt.getPoint());
        if (row < 0) {
            return;
        }
        startEditing((UUID) tableCategories.getValueAt(row, 0));
    }//GEN-LAST:event_tableCategoriesMouseClicked

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearForm();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        updateCategory();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        addCategory();
    }//GEN-LAST:event_btnAddActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxFilter;
    private javax.swing.JComboBox<String> boxOrder;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDirection;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelConteinerForms;
    private javax.swing.JPanel panelConteinerTable;
    private javax.swing.JTable tableCategories;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
