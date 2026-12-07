package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.domain.model.Role;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.AuthApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.UserApi;
import com.proyecto.ventas_online.infrastructure.dto.user.CreateUserRequest;
import com.proyecto.ventas_online.infrastructure.dto.user.UpdateUserRequest;
import com.proyecto.ventas_online.infrastructure.dto.user.UserResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles.UserManagementPanelStyle;
import jakarta.validation.ConstraintViolationException;
import lombok.Getter;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import javax.swing.DefaultComboBoxModel;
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
public class UserManagementPanel extends javax.swing.JPanel implements Refreshable {

    private final UserApi userApi;
    private final AuthApi authApi;

    private List<UserResponse> allUsers = new ArrayList<>();

    private boolean descending = false;
    private UUID editingId;

    public UserManagementPanel(UserApi userApi, AuthApi authApi) {
        initComponents();
        UserManagementPanelStyle.initStyle(this);

        btnUpdate.setEnabled(false);

        this.userApi = userApi;
        this.authApi = authApi;

        boxRole.setModel(new DefaultComboBoxModel<>(
                Arrays.stream(Role.values()).map(Role::name).toArray(String[]::new)));
        btnUpdate.setEnabled(false);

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
        jLabel7 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        txtLastName = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        boxRole = new javax.swing.JComboBox<>();
        txtPwd = new javax.swing.JTextField();
        txtConfirmPwd = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        panelConteinerTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableUSers = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelConteinerForms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        panelConteinerForms.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 170, -1));

        jLabel1.setText("Buscar:");
        panelConteinerForms.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, -1, -1));

        boxOrder.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre", "Apellido", "Email", "Rol" }));
        panelConteinerForms.add(boxOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 160, 169, -1));

        jLabel2.setText("Ordenar:");
        panelConteinerForms.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 140, -1, -1));

        jLabel3.setText("Filtrar:");
        panelConteinerForms.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 140, -1, -1));

        boxFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre", "Apellido", "Email", "Rol" }));
        panelConteinerForms.add(boxFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 160, 155, -1));

        btnDirection.setText("ASC");
        panelConteinerForms.add(btnDirection, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 160, -1, -1));
        panelConteinerForms.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 148, -1));

        jLabel4.setText("Nombre:");
        panelConteinerForms.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        jLabel7.setText("Apellido:");
        panelConteinerForms.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        btnAdd.setText("Agregar");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        panelConteinerForms.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 160, 88, -1));

        btnUpdate.setText("Actualizar");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        panelConteinerForms.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 120, -1, -1));

        btnClear.setText("Limpiar");
        btnClear.addActionListener(this::btnClearActionPerformed);
        panelConteinerForms.add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 40, 88, -1));
        panelConteinerForms.add(txtLastName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 150, -1));
        panelConteinerForms.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 40, 160, -1));

        jLabel5.setText("Email:");
        panelConteinerForms.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 20, -1, -1));

        boxRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CLIENTE", "ADMIN" }));
        panelConteinerForms.add(boxRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 120, -1));
        panelConteinerForms.add(txtPwd, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 40, 160, -1));
        panelConteinerForms.add(txtConfirmPwd, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 100, 160, -1));

        jLabel6.setText("Contraseña:");
        panelConteinerForms.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 20, -1, -1));

        jLabel8.setText("Confirmar contraseña:");
        panelConteinerForms.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 80, -1, -1));

        jLabel9.setText("Rol:");
        panelConteinerForms.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, -1, -1));

        add(panelConteinerForms, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 840, 190));

        tableUSers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Email", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableUSers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableUSersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableUSers);
        if (tableUSers.getColumnModel().getColumnCount() > 0) {
            tableUSers.getColumnModel().getColumn(0).setResizable(false);
            tableUSers.getColumnModel().getColumn(1).setResizable(false);
            tableUSers.getColumnModel().getColumn(2).setResizable(false);
            tableUSers.getColumnModel().getColumn(3).setResizable(false);
            tableUSers.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout panelConteinerTableLayout = new javax.swing.GroupLayout(panelConteinerTable);
        panelConteinerTable.setLayout(panelConteinerTableLayout);
        panelConteinerTableLayout.setHorizontalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConteinerTableLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 790, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelConteinerTableLayout.setVerticalGroup(
            panelConteinerTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConteinerTableLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        add(panelConteinerTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 820, 330));
    }// </editor-fold>//GEN-END:initComponents

    public void loadData() {
        tableUSers.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<List<UserResponse>, Void>() {
            @Override
            protected List<UserResponse> doInBackground() {
                return userApi.findAll();
            }

            @Override
            protected void done() {
                try {
                    allUsers = get();
                    renderTable();
                } catch (Exception e) {
                    handleLoadError(e);
                } finally {
                    tableUSers.setCursor(Cursor.getDefaultCursor());
                }
            }
        }.execute();
    }

    public void renderTable() {
        List<UserResponse> list = applyFilterAndSearch();
        applySorting(list);

        DefaultTableModel model = (DefaultTableModel) tableUSers.getModel();
        model.setRowCount(0);
        for (UserResponse u : list) {
            model.addRow(toTableRow(u));
        }
    }

    private List<UserResponse> applyFilterAndSearch() {
        String field = boxFilter.getSelectedItem().toString();
        String query = txtSearch.getText().trim().toLowerCase();

        if (query.isEmpty()) {
            return new ArrayList<>(allUsers);
        }
        return allUsers.stream()
                .filter(u -> matchesField(u, field, query))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private boolean matchesField(UserResponse u, String field, String query) {
        return switch (field) {
            case "ID" ->
                u.id().toString().toLowerCase().contains(query);
            case "Nombre" ->
                u.name().toLowerCase().contains(query);
            case "Apellido" ->
                u.lastname().toLowerCase().contains(query);
            case "Email" ->
                u.email().toLowerCase().contains(query);
            case "Rol" ->
                u.role().name().toLowerCase().contains(query);
            default ->
                u.name().toLowerCase().contains(query)
                || u.lastname().toLowerCase().contains(query)
                || u.email().toLowerCase().contains(query);
        };
    }

    private void applySorting(List<UserResponse> list) {
        String criteria = boxOrder.getSelectedItem().toString();

        if ("Ninguno".equals(criteria)) {
            if (descending) {
                Collections.reverse(list);
            }
            return;
        }
        Comparator<UserResponse> comparator = buildComparator(criteria);
        list.sort(descending ? comparator.reversed() : comparator);
    }

    private Comparator<UserResponse> buildComparator(String criteria) {
        return switch (criteria) {
            case "ID" ->
                Comparator.comparing(UserResponse::id);
            case "Nombre" ->
                Comparator.comparing(u -> u.name().toLowerCase());
            case "Apellido" ->
                Comparator.comparing(u -> u.lastname().toLowerCase());
            case "Email" ->
                Comparator.comparing(u -> u.email().toLowerCase());
            case "Rol" ->
                Comparator.comparing(u -> u.role().name());
            default ->
                (a, b) -> 0;
        };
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

// ---------- formulario ----------
    private Role readRole() {
        return Role.valueOf((String) boxRole.getSelectedItem());
    }

// creating = true: la contraseña es obligatoria. false: es opcional (vacía = no cambiarla)
    private String validateForm(boolean creating) {
        String name = txtName.getText().trim();
        String lastname = txtLastName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = txtPwd.getText();
        String confirm = txtConfirmPwd.getText();

        if (name.isBlank()) {
            return "El nombre es obligatorio";
        }
        if (name.length() > 50) {
            return "El nombre no puede superar los 50 caracteres";
        }
        if (lastname.isBlank()) {
            return "El apellido es obligatorio";
        }
        if (lastname.length() > 50) {
            return "El apellido no puede superar los 50 caracteres";
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            return "El correo no tiene un formato válido";
        }
        if (boxRole.getSelectedItem() == null) {
            return "Selecciona un rol";
        }

        boolean hasPassword = !password.isBlank();
        if (creating && !hasPassword) {
            return "La contraseña es obligatoria";
        }
        if (hasPassword) {
            if (password.length() < 8 || password.length() > 72) {
                return "La contraseña debe tener entre 8 y 72 caracteres";
            }
            if (!password.equals(confirm)) {
                return "Las contraseñas no coinciden";
            }
        }
        return null;
    }

    private void addUser() {
        String error = validateForm(true);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CreateUserRequest request = new CreateUserRequest(
                txtName.getText().trim(),
                txtLastName.getText().trim(),
                txtEmail.getText().trim(),
                txtPwd.getText(),
                readRole());

        btnAdd.setEnabled(false);

        new SwingWorker<UserResponse, Void>() {
            @Override
            protected UserResponse doInBackground() {
                return userApi.create(request);
            }

            @Override
            protected void done() {
                try {
                    UserResponse created = get();
                    clearForm();
                    loadData();
                    JOptionPane.showMessageDialog(UserManagementPanel.this,
                            "Usuario agregado: " + created.name(),
                            "Usuarios", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    handleSaveError(e);
                } finally {
                    btnAdd.setEnabled(true);
                }
            }
        }.execute();
    }

    private void updateUser() {
        if (editingId == null) {
            return;
        }

        String error = validateForm(false);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // contraseña vacía = null: el servicio conserva el hash que ya tiene
        String newPassword = txtPwd.getText();
        String passwordToSend = newPassword.isBlank() ? null : newPassword;

        // solo si hay contraseña nueva se pide la confirmación de quien está en sesión
        String currentPassword = null;
        if (passwordToSend != null) {
            currentPassword = askAdminPassword();
            if (currentPassword == null) {
                return;      // canceló: no se guarda nada
            }
        }

        UpdateUserRequest request = new UpdateUserRequest(
                editingId,
                txtName.getText().trim(),
                txtLastName.getText().trim(),
                txtEmail.getText().trim(),
                passwordToSend,
                currentPassword,
                readRole());

        btnUpdate.setEnabled(false);

        new SwingWorker<UserResponse, Void>() {
            @Override
            protected UserResponse doInBackground() {
                return userApi.update(request);
            }

            @Override
            protected void done() {
                try {
                    UserResponse updated = get();
                    clearForm();
                    loadData();
                    JOptionPane.showMessageDialog(UserManagementPanel.this,
                            "Usuario actualizado: " + updated.name(),
                            "Usuarios", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    btnUpdate.setEnabled(true);       // sigue editando: puede corregir y reintentar
                    boxRole.setEnabled(false);
                    handleSaveError(e);
                }
            }
        }.execute();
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

// Los datos del formulario ya están en la tabla, así que no hace falta pedirlos al backend
    private void startEditing(UUID id) {
        /*UUID currentUserId = authApi.getCurrentSession().userId();
        boolean editingHimself = Objects.equals(id, currentUserId);

        boxRole.setEnabled(!editingHimself);*/

        allUsers.stream()
                .filter(u -> u.id().equals(id))
                .findFirst()
                .ifPresent(this::fillForm);
    }

    private void fillForm(UserResponse u) {
        editingId = u.id();
        txtName.setText(u.name());
        txtLastName.setText(u.lastname());
        txtEmail.setText(u.email());
        boxRole.setSelectedItem(u.role().name());
        txtPwd.setText("");          // la contraseña nunca se muestra
        txtConfirmPwd.setText("");
        setEditing(true);
    }

    private void clearForm() {
        txtName.setText("");
        txtLastName.setText("");
        txtEmail.setText("");
        txtPwd.setText("");
        txtConfirmPwd.setText("");
        boxRole.setSelectedIndex(0);
        boxRole.setEnabled(true);

        editingId = null;
        setEditing(false);
    }

    private void setEditing(boolean editing) {
        btnUpdate.setEnabled(editing);
        btnAdd.setEnabled(!editing);
        jLabel6.setText(editing ? "Nueva contraseña (opcional):" : "Contraseña:");
    }

    private void handleSaveError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String message = (cause instanceof DomainException || cause instanceof ConstraintViolationException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, message, "No se pudo completar la operación", JOptionPane.WARNING_MESSAGE);
    }

// ---------- menú contextual y eliminar ----------
    private void setupRowMenu() {
        JMenuItem itemEdit = new JMenuItem("Editar");
        JMenuItem itemDelete = new JMenuItem("Eliminar");

        itemEdit.addActionListener(e -> {
            UUID id = selectedUserId();
            if (id != null) {
                startEditing(id);
            }
        });
        itemDelete.addActionListener(e -> deleteSelectedUser());

        JPopupMenu menu = new JPopupMenu();
        menu.add(itemEdit);
        menu.add(itemDelete);

        tableUSers.addMouseListener(new MouseAdapter() {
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
        int row = tableUSers.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        tableUSers.setRowSelectionInterval(row, row);
        menu.show(e.getComponent(), e.getX(), e.getY());
    }

    private UUID selectedUserId() {
        int row = tableUSers.getSelectedRow();
        return row < 0 ? null : (UUID) tableUSers.getValueAt(row, 0);
    }

    private void deleteSelectedUser() {
        UUID id = selectedUserId();
        if (id == null) {
            return;
        }

        // un admin que se elimina a sí mismo se queda sin acceso al sistema
        if (id.equals(authApi.getCurrentSession().userId())) {
            JOptionPane.showMessageDialog(this, "No puedes eliminar tu propia cuenta",
                    "Acción no permitida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String email = String.valueOf(tableUSers.getValueAt(tableUSers.getSelectedRow(), 3));
        int answer = JOptionPane.showConfirmDialog(this,
                "¿Eliminar al usuario " + email + "?\nEsta acción no se puede deshacer.",
                "Eliminar usuario", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                userApi.delete(id);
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
                    handleSaveError(e);
                    loadData();
                }
            }
        }.execute();
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        addUser();
    }//GEN-LAST:event_btnAddActionPerformed

    private void tableUSersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableUSersMouseClicked
        if (evt.getClickCount() != 2 || !SwingUtilities.isLeftMouseButton(evt)) {
            return;
        }
        int row = tableUSers.rowAtPoint(evt.getPoint());
        if (row < 0) {
            return;
        }
        startEditing((UUID) tableUSers.getValueAt(row, 0));
    }//GEN-LAST:event_tableUSersMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        updateUser();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearForm();
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxFilter;
    private javax.swing.JComboBox<String> boxOrder;
    private javax.swing.JComboBox<String> boxRole;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDirection;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelConteinerForms;
    private javax.swing.JPanel panelConteinerTable;
    private javax.swing.JTable tableUSers;
    private javax.swing.JTextField txtConfirmPwd;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPwd;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
