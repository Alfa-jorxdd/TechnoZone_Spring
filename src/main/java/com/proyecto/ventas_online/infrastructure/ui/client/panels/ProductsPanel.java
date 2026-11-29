package com.proyecto.ventas_online.infrastructure.ui.client.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CartApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CategoryApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.ProductApi;
import com.proyecto.ventas_online.infrastructure.dto.cart.AddProductToCartRequest;
import com.proyecto.ventas_online.infrastructure.dto.category.CategoryResponse;
import com.proyecto.ventas_online.infrastructure.dto.product.ProductResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.styles.ProductsPanelStyle;
import jakarta.validation.ConstraintViolationException;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPanel extends JPanel implements Refreshable {

    private static final String BY_NAME = "Nombre";
    private static final String BY_CATEGORY = "Categoría";
    private static final String BY_PRICE = "Precio";
    private static final String NO_CATEGORY = "Sin categoría";

    private final ProductApi productApi;
    private final CartApi cartApi;
    private final CategoryApi categoryApi;

    private final JPanel content = new JPanel();
    private final JComboBox<String> boxFilter = new JComboBox<>(new String[]{BY_NAME, BY_CATEGORY, BY_PRICE});
    private final JTextField txtSearch = new JTextField(20);

    // datos del último refresh(); el buscador filtra sobre ellos sin ir al backend
    private List<ProductResponse> allProducts = new ArrayList<>();
    private Map<UUID, String> categoryNames = new HashMap<>();

    public ProductsPanel(ProductApi productApi, CartApi cartApi, CategoryApi categoryApi) {
        this.productApi = productApi;
        this.cartApi = cartApi;
        this.categoryApi = categoryApi;
        ProductsPanelStyle.initStyle(this);

        setLayout(new BorderLayout());

        add(buildSearchBar(), BorderLayout.NORTH);

        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(content, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel buildSearchBar() {
        txtSearch.putClientProperty("JTextField.placeholderText", "Buscar productos");
        boxFilter.addActionListener(e -> render());
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { render(); }
            @Override public void removeUpdate(DocumentEvent e)  { render(); }
            @Override public void changedUpdate(DocumentEvent e) { render(); }
        });

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        bar.add(new JLabel("Filtrar por:"));
        bar.add(boxFilter);
        bar.add(txtSearch);
        return bar;
    }

    // ---------- carga de datos ----------

    @Override
    public void refresh() {
        allProducts = productApi.findAll();
        categoryNames = loadCategoryNames();
        render();
    }

    private Map<UUID, String> loadCategoryNames() {
        try {
            return categoryApi.findAll().stream()
                    .collect(Collectors.toMap(CategoryResponse::id, CategoryResponse::name, (a, b) -> a));
        } catch (DomainException e) {
            return new HashMap<>();      // los productos quedarán en "Sin categoría"
        }
    }

    // ---------- pintado ----------

    private void render() {
        content.removeAll();

        List<ProductResponse> visible = filterProducts();
        if (visible.isEmpty()) {
            content.add(emptyMessage(allProducts.isEmpty()
                    ? "No hay productos disponibles"
                    : "No hay productos que coincidan con la búsqueda"));
        } else {
            addSections(visible);
        }

        content.revalidate();
        content.repaint();
    }

    // una sección por categoría; las que no tienen productos no se crean
    private void addSections(List<ProductResponse> products) {
        Map<String, List<ProductResponse>> byCategory = products.stream()
                .collect(Collectors.groupingBy(this::categoryNameOf,
                        () -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER),
                        Collectors.toList()));

        List<ProductResponse> uncategorized = byCategory.remove(NO_CATEGORY);   // va al final
        byCategory.forEach((name, list) -> content.add(buildSection(name, list)));
        if (uncategorized != null) {
            content.add(buildSection(NO_CATEGORY, uncategorized));
        }
    }

    private JPanel buildSection(String title, List<ProductResponse> products) {
        JLabel header = new JLabel(title);
        header.putClientProperty("FlatLaf.styleClass", "h3");
        header.setBorder(BorderFactory.createEmptyBorder(12, 4, 8, 4));

        JPanel grid = new JPanel(new GridLayout(0, 3, 16, 16));
        for (ProductResponse p : products) {
            grid.add(new ProductCard(p, this::addToCart));
        }

        JPanel section = new JPanel(new BorderLayout());
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(header, BorderLayout.NORTH);
        section.add(grid, BorderLayout.CENTER);
        return section;
    }

    private JLabel emptyMessage(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        return label;
    }

    // ---------- búsqueda ----------

    private List<ProductResponse> filterProducts() {
        String query = txtSearch.getText().trim().toLowerCase().replace(',', '.');
        if (query.isEmpty()) {
            return allProducts;
        }
        String field = String.valueOf(boxFilter.getSelectedItem());
        return allProducts.stream().filter(p -> matches(p, field, query)).toList();
    }

    private boolean matches(ProductResponse product, String field, String query) {
        return switch (field) {
            case BY_CATEGORY -> categoryNameOf(product).toLowerCase().contains(query);
            case BY_PRICE -> String.format(Locale.ROOT, "%.2f", product.price()).contains(query);
            default -> product.name().toLowerCase().contains(query);
        };
    }

    private String categoryNameOf(ProductResponse product) {
        return categoryNames.getOrDefault(product.idCategory(), NO_CATEGORY);
    }

    // ---------- acción (sin cambios) ----------

    private void addToCart(ProductResponse product) {
        try {
            cartApi.addProduct(new AddProductToCartRequest(product.id(), 1));
            JOptionPane.showMessageDialog(this, "Agregado: " + product.name(),
                    "Carrito", JOptionPane.INFORMATION_MESSAGE);
        } catch (DomainException | ConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "No se pudo agregar", JOptionPane.WARNING_MESSAGE);
        }
    }

    @Override
    public String toString() {
        return "products";
    }
}
