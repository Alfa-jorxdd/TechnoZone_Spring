package com.proyecto.ventas_online.infrastructure.ui.admin.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CategoryApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.ProductApi;
import com.proyecto.ventas_online.infrastructure.dto.category.CategoryResponse;
import com.proyecto.ventas_online.infrastructure.dto.product.CreateProductRequest;
import com.proyecto.ventas_online.infrastructure.dto.product.ProductResponse;
import com.proyecto.ventas_online.infrastructure.dto.product.UpdateProductRequest;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.admin.panels.styles.ProductoManagementPanelStyle;
import jakarta.validation.ConstraintViolationException;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFileChooser;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JSpinner;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.NumberFormatter;
import lombok.Getter;

@Getter
public class ProductoManagementPanel extends javax.swing.JPanel implements Refreshable {

    private JFileChooser fileChooser;

    private final ProductApi productApi;
    private final CategoryApi categoryApi;

    private List<ProductResponse> allProducts = new ArrayList<>();
    private Map<UUID, String> categoryMap = new HashMap<>();

    private boolean descending = false;
    private UUID editingId;

    public ProductoManagementPanel(ProductApi productApi, CategoryApi categoryApi) {
        initComponents();
        ProductoManagementPanelStyle.initStyle(this);
        btnUpdate.setEnabled(false);

        this.productApi = productApi;
        this.categoryApi = categoryApi;

        this.txtPathImage.setEnabled(false);
        JSpinner.NumberEditor editorEntero = new JSpinner.NumberEditor(this.spinerStock, "#");
        NumberFormatter formatterEntero = (NumberFormatter) editorEntero.getTextField().getFormatter();
        formatterEntero.setAllowsInvalid(false);
        this.spinerStock.setEditor(editorEntero);

        JSpinner.NumberEditor editorDecimal = new JSpinner.NumberEditor(spinerPrice, "0.00");
        NumberFormatter formatterDecimal = (NumberFormatter) editorDecimal.getTextField().getFormatter();
        formatterDecimal.setAllowsInvalid(false);
        this.spinerPrice.setEditor(editorDecimal);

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
        jScrollPane2 = new javax.swing.JScrollPane();
        areaDescription = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        spinerPrice = new javax.swing.JSpinner();
        boxCategorie = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        spinerStock = new javax.swing.JSpinner();
        jLabel8 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        txtPathImage = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        btnSelectImage = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        panelConteinerTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableProducts = new javax.swing.JTable();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelConteinerForms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        panelConteinerForms.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 170, -1));

        jLabel1.setText("Buscar:");
        panelConteinerForms.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, -1, -1));

        boxOrder.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre", "Descripcion", "Precio", "Categoria", "Stock" }));
        panelConteinerForms.add(boxOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 160, 169, -1));

        jLabel2.setText("Ordenar:");
        panelConteinerForms.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 140, -1, -1));

        jLabel3.setText("Filtrar:");
        panelConteinerForms.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 140, -1, -1));

        boxFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ninguno", "ID", "Nombre", "Descripcion", "Precio", "Categoria", "Stock" }));
        panelConteinerForms.add(boxFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 160, 155, -1));

        btnDirection.setText("ASC");
        panelConteinerForms.add(btnDirection, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 160, -1, -1));
        panelConteinerForms.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 148, -1));

        jLabel4.setText("Nombre:");
        panelConteinerForms.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        areaDescription.setColumns(20);
        areaDescription.setRows(5);
        jScrollPane2.setViewportView(areaDescription);

        panelConteinerForms.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 30, 190, 70));

        jLabel5.setText("Descripción:");
        panelConteinerForms.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, -1, -1));

        spinerPrice.setModel(new javax.swing.SpinnerNumberModel(0.0d, null, 99999.99d, 1.0d));
        panelConteinerForms.add(spinerPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 30, 120, -1));

        panelConteinerForms.add(boxCategorie, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 150, -1));

        jLabel6.setText("Precio");
        panelConteinerForms.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 10, -1, -1));

        jLabel7.setText("Categoria");
        panelConteinerForms.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        spinerStock.setModel(new javax.swing.SpinnerNumberModel(0, null, 999, 1));
        panelConteinerForms.add(spinerStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 124, -1));

        jLabel8.setText("Stock");
        panelConteinerForms.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 70, -1, -1));

        btnAdd.setText("Agregar");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        panelConteinerForms.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 160, 88, -1));
        panelConteinerForms.add(txtPathImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 30, 140, -1));

        jLabel9.setText("Imagen");
        panelConteinerForms.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 10, -1, -1));

        btnSelectImage.setText("Seleccionar");
        btnSelectImage.addActionListener(this::btnSelectImageActionPerformed);
        panelConteinerForms.add(btnSelectImage, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 110, -1));

        btnUpdate.setText("Actualizar");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        panelConteinerForms.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 120, -1, -1));

        btnClear.setText("Limpiar");
        btnClear.addActionListener(this::btnClearActionPerformed);
        panelConteinerForms.add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 30, 88, -1));

        add(panelConteinerForms, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 840, 200));

        panelConteinerTable.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Precio", "Categoria", "Stock"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableProducts);
        if (tableProducts.getColumnModel().getColumnCount() > 0) {
            tableProducts.getColumnModel().getColumn(0).setMinWidth(20);
            tableProducts.getColumnModel().getColumn(0).setMaxWidth(100);
            tableProducts.getColumnModel().getColumn(1).setResizable(false);
            tableProducts.getColumnModel().getColumn(2).setResizable(false);
            tableProducts.getColumnModel().getColumn(3).setResizable(false);
            tableProducts.getColumnModel().getColumn(4).setResizable(false);
            tableProducts.getColumnModel().getColumn(5).setResizable(false);
        }

        panelConteinerTable.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 780, 300));

        add(panelConteinerTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 790, 330));
    }// </editor-fold>//GEN-END:initComponents
    // 1. CARGAR DESDE BACKEND (Llámalo en el constructor y al crear/editar/eliminar)

    private record LoadedData(List<ProductResponse> products, List<CategoryResponse> categories) {

    }

    public void loadData() {
        tableProducts.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        new SwingWorker<LoadedData, Void>() {
            @Override
            protected LoadedData doInBackground() {
                return new LoadedData(productApi.findAll(), categoryApi.findAll());
            }

            @Override
            protected void done() {
                try {
                    LoadedData data = get();
                    UUID previousCategory = selectedCategoryId();

                    allProducts = data.products();
                    categoryMap = mapCategories(data.categories());
                    boxCategorie.setModel(new DefaultComboBoxModel<>(
                            categoryMap.values().toArray(new String[0])));

                    if (previousCategory != null && categoryMap.containsKey(previousCategory)) {
                        boxCategorie.setSelectedItem(categoryMap.get(previousCategory));
                    }
                    renderTable();
                } catch (Exception e) {
                    handleLoadError(e);
                } finally {
                    tableProducts.setCursor(Cursor.getDefaultCursor());
                }
            }
        }.execute();
    }

    // 2. PINTAR TABLA EN MEMORIA (Llámalo desde tus eventos de filtro, búsqueda, orden y ASC/DESC)
    public void renderTable() {
        List<ProductResponse> processedList = applyFilterAndSearch();
        applySorting(processedList);

        DefaultTableModel model = (DefaultTableModel) tableProducts.getModel();
        model.setRowCount(0);

        for (ProductResponse p : processedList) {
            model.addRow(toTableRow(p));
        }
    }

    // Convierte la lista de categorías en un Map<UUID, String>
    private Map<UUID, String> mapCategories(List<CategoryResponse> categories) {
        return categories.stream()
                .sorted(Comparator.comparing(CategoryResponse::name))
                .collect(Collectors.toMap(CategoryResponse::id, CategoryResponse::name,
                        (a, b) -> a, LinkedHashMap::new));
    }

    // Filtra y busca sobre la lista en memoria
    private List<ProductResponse> applyFilterAndSearch() {
        String field = boxFilter.getSelectedItem().toString();
        String query = txtSearch.getText().trim().toLowerCase();

        if (query.isEmpty()) {
            return new ArrayList<>(allProducts);
        }

        return allProducts.stream()
                .filter(p -> matchesField(p, field, query))
                .collect(Collectors.toCollection(ArrayList::new));
    }

// Evalúa si un producto coincide con el texto buscado según la columna elegida
    private boolean matchesField(ProductResponse p, String field, String query) {
        String categoryName = categoryMap.getOrDefault(p.idCategory(), "Sin categoría").toLowerCase();

        return switch (field) {
            case "ID" ->
                p.id().toString().toLowerCase().contains(query);
            case "Nombre" ->
                p.name().toLowerCase().contains(query);
            case "Descripcion" ->
                p.description().toLowerCase().contains(query);
            case "Categoria" ->
                categoryName.contains(query);
            case "Precio" ->
                String.valueOf(p.price()).contains(query);
            case "Stock" ->
                String.valueOf(p.stock()).contains(query);
            case "Ninguno" -> // Busca en los campos principales si no eligió columna específica
                p.name().toLowerCase().contains(query)
                || p.description().toLowerCase().contains(query)
                || categoryName.contains(query);
            default ->
                true;
        };
    }

// Ordena la lista según el criterio y el botón ASC/DESC
    private void applySorting(List<ProductResponse> list) {
        String criteria = boxOrder.getSelectedItem().toString();

        if ("Ninguno".equals(criteria)) {
            if (descending) {
                Collections.reverse(list);
            }
            return;
        }

        Comparator<ProductResponse> comparator = buildComparator(criteria);
        list.sort(descending ? comparator.reversed() : comparator);
    }

// Crea el comparador según la columna elegida
    private Comparator<ProductResponse> buildComparator(String criteria) {
        return switch (criteria) {
            case "ID" ->
                Comparator.comparing(ProductResponse::id);
            case "Nombre" ->
                Comparator.comparing(p -> p.name().toLowerCase());
            case "Descripcion" ->
                Comparator.comparing(p -> p.description().toLowerCase());
            case "Categoria" ->
                Comparator.comparing(p -> categoryMap.getOrDefault(p.idCategory(), "").toLowerCase());
            case "Precio" ->
                Comparator.comparing(ProductResponse::price);
            case "Stock" ->
                Comparator.comparing(ProductResponse::stock);
            default ->
                (p1, p2) -> 0;
        };
    }

// Transforma un producto en una fila de la tabla
    private Object[] toTableRow(ProductResponse p) {
        return new Object[]{
            p.id(),
            p.name(),
            p.description(),
            p.price(),
            categoryMap.getOrDefault(p.idCategory(), "Sin categoría"),
            p.stock()
        };
    }

// Maneja excepciones de forma limpia
    private void handleLoadError(Exception e) {
        Throwable cause = (e instanceof ExecutionException) ? e.getCause() : e;
        String msg = (cause instanceof DomainException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(null, msg);
    }

    private void addProduct() {
        String error = validateForm();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;                                   // el usuario corrige y vuelve a pulsar
        }

        CreateProductRequest request = buildCreateRequest();
        btnAdd.setEnabled(false);                   // evita doble clic mientras guarda

        new SwingWorker<ProductResponse, Void>() {
            @Override
            protected ProductResponse doInBackground() {
                return productApi.create(request);
            }

            @Override
            protected void done() {
                try {
                    ProductResponse created = get();
                    clearForm();
                    loadData();                       // recarga y repinta la tabla
                    JOptionPane.showMessageDialog(ProductoManagementPanel.this,
                            "Producto agregado: " + created.name(),
                            "Productos", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    handleSaveError(e);
                } finally {
                    btnAdd.setEnabled(true);
                }
            }
        }.execute();
    }

    // Devuelve el mensaje del primer error, o null si todo está bien
    private String validateForm() {
        String name = txtName.getText().trim();
        String description = areaDescription.getText().trim();

        if (name.isBlank()) {
            return "El nombre es obligatorio";
        }
        if (name.length() > 100) {
            return "El nombre no puede superar los 100 caracteres";
        }
        if (description.isBlank()) {
            return "La descripción es obligatoria";
        }
        if (description.length() > 500) {
            return "La descripción no puede superar los 500 caracteres";
        }
        if (readPrice().signum() <= 0) {
            return "El precio debe ser mayor a 0";
        }
        if (readStock() < 0) {
            return "El stock no puede ser negativo";
        }
        if (selectedCategoryId() == null) {
            return "Selecciona una categoría";
        }
        return null;
    }

    private BigDecimal readPrice() {
        double value = ((Number) spinerPrice.getValue()).doubleValue();
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP);
    }

    private int readStock() {
        return ((Number) spinerStock.getValue()).intValue();
    }

    private CreateProductRequest buildCreateRequest() {
        String path = txtPathImage.getText().trim();
        return new CreateProductRequest(
                txtName.getText().trim(),
                areaDescription.getText().trim(),
                readPrice(),
                selectedCategoryId(),
                path.isBlank() ? null : path,
                readStock());
    }

    private UUID selectedCategoryId() {
        String name = (String) boxCategorie.getSelectedItem();
        return categoryMap.entrySet().stream()
                .filter(e -> e.getValue().equals(name))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    private void clearForm() {
        txtName.setText("");
        areaDescription.setText("");
        txtPathImage.setText("");
        spinerPrice.setValue(0.0);
        spinerStock.setValue(0);
        if (boxCategorie.getItemCount() > 0) {
            boxCategorie.setSelectedIndex(0);
        }

        editingId = null;      // <-- faltaba
        setEditing(false);
    }

    private void handleSaveError(Exception e) {
        Throwable cause = (e instanceof ExecutionException && e.getCause() != null) ? e.getCause() : e;
        String message = (cause instanceof DomainException || cause instanceof ConstraintViolationException)
                ? cause.getMessage()
                : "Error inesperado: " + cause.getMessage();
        JOptionPane.showMessageDialog(this, message, "No se pudo completar la operación", JOptionPane.WARNING_MESSAGE);
    }

    private void loadProductIntoForm(UUID id) {
        new SwingWorker<ProductResponse, Void>() {
            @Override
            protected ProductResponse doInBackground() {
                return productApi.findById(id);
            }

            @Override
            protected void done() {
                try {
                    fillForm(get());
                } catch (Exception e) {
                    handleSaveError(e);
                    loadData();       // si el producto ya no existe, la tabla se actualiza
                }
            }
        }.execute();
    }

    private void fillForm(ProductResponse p) {
        editingId = p.id();
        txtName.setText(p.name());
        areaDescription.setText(p.description());
        spinerPrice.setValue(p.price().doubleValue());
        spinerStock.setValue(p.stock());
        txtPathImage.setText(p.imagePath() == null ? "" : p.imagePath());

        String categoryName = categoryMap.get(p.idCategory());
        if (categoryName != null) {
            boxCategorie.setSelectedItem(categoryName);
        }

        setEditing(true);
    }

    private void setEditing(boolean editing) {
        btnUpdate.setEnabled(editing);
        btnAdd.setEnabled(!editing);       // en modo edición no se puede "agregar" por error
    }

    private void updateProduct() {
        if (editingId == null) {
            return;
        }

        String error = validateForm();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String path = txtPathImage.getText().trim();
        UpdateProductRequest request = new UpdateProductRequest(
                editingId,
                txtName.getText().trim(),
                areaDescription.getText().trim(),
                readPrice(),
                selectedCategoryId(),
                path.isBlank() ? null : path,
                readStock());

        btnUpdate.setEnabled(false);          // evita doble clic mientras guarda

        new SwingWorker<ProductResponse, Void>() {
            @Override
            protected ProductResponse doInBackground() {
                return productApi.update(request);
            }

            @Override
            protected void done() {
                try {
                    ProductResponse updated = get();
                    clearForm();
                    loadData();
                    JOptionPane.showMessageDialog(ProductoManagementPanel.this,
                            "Producto actualizado: " + updated.name(),
                            "Productos", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    btnUpdate.setEnabled(true);   // sigue editando: puede corregir y reintentar
                    handleSaveError(e);
                }
            }
        }.execute();
    }

    private void setupRowMenu() {
        JMenuItem itemEdit = new JMenuItem("Editar");
        JMenuItem itemDelete = new JMenuItem("Eliminar");

        itemEdit.addActionListener(e -> {
            UUID id = selectedProductId();
            if (id != null) {
                loadProductIntoForm(id);
            }
        });
        itemDelete.addActionListener(e -> deleteSelectedProduct());

        JPopupMenu menu = new JPopupMenu();
        menu.add(itemEdit);
        menu.add(itemDelete);

        tableProducts.addMouseListener(new MouseAdapter() {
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
        int row = tableProducts.rowAtPoint(e.getPoint());
        if (row < 0) {
            return;
        }
        tableProducts.setRowSelectionInterval(row, row);   // el clic derecho no selecciona por sí solo
        menu.show(e.getComponent(), e.getX(), e.getY());
    }

    private UUID selectedProductId() {
        int row = tableProducts.getSelectedRow();
        return row < 0 ? null : (UUID) tableProducts.getValueAt(row, 0);
    }

    private void deleteSelectedProduct() {
        UUID id = selectedProductId();
        if (id == null) {
            return;
        }
        String name = String.valueOf(tableProducts.getValueAt(tableProducts.getSelectedRow(), 1));

        int answer = JOptionPane.showConfirmDialog(this,
                "¿Eliminar «" + name + "»?\nTambién se quitará de los carritos de los clientes.",
                "Eliminar producto", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                productApi.delete(id);
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    if (id.equals(editingId)) {
                        clearForm();   // se estaba editando justo ese producto
                    }
                    loadData();
                } catch (Exception e) {
                    handleSaveError(e);
                    loadData();      // si ya no existía, la tabla se actualiza igual
                }
            }
        }.execute();
    }

    private void btnSelectImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelectImageActionPerformed
        File carpetaImagenes = new File("src/main/resources/images_small");
        this.fileChooser = new JFileChooser(carpetaImagenes);

        int resultado = fileChooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            String pathRelative = "/images_small/" + fileChooser.getSelectedFile().getName();
            txtPathImage.setText(pathRelative);
        }
    }//GEN-LAST:event_btnSelectImageActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        addProduct();
    }//GEN-LAST:event_btnAddActionPerformed

    private void tableProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableProductsMouseClicked
        if (evt.getClickCount() != 2 || !SwingUtilities.isLeftMouseButton(evt)) {
            return;
        }
        int row = tableProducts.rowAtPoint(evt.getPoint());
        if (row < 0) {
            return;
        }
        loadProductIntoForm((UUID) tableProducts.getValueAt(row, 0));   // columna 0 = id
    }//GEN-LAST:event_tableProductsMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        updateProduct();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clearForm();
    }//GEN-LAST:event_btnClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaDescription;
    private javax.swing.JComboBox<String> boxCategorie;
    private javax.swing.JComboBox<String> boxFilter;
    private javax.swing.JComboBox<String> boxOrder;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDirection;
    private javax.swing.JButton btnSelectImage;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel panelConteinerForms;
    private javax.swing.JPanel panelConteinerTable;
    private javax.swing.JSpinner spinerPrice;
    private javax.swing.JSpinner spinerStock;
    private javax.swing.JTable tableProducts;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPathImage;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
