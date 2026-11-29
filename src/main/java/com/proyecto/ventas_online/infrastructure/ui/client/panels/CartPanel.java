package com.proyecto.ventas_online.infrastructure.ui.client.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CartApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.CategoryApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.ProductApi;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.dto.cart.AddProductToCartRequest;
import com.proyecto.ventas_online.infrastructure.dto.cart.CartItemResponse;
import com.proyecto.ventas_online.infrastructure.dto.cart.CartResponse;
import com.proyecto.ventas_online.infrastructure.dto.cart.DecreaseProductRequest;
import com.proyecto.ventas_online.infrastructure.dto.category.CategoryResponse;
import com.proyecto.ventas_online.infrastructure.dto.product.ProductResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import com.proyecto.ventas_online.infrastructure.ui.client.panels.payment.PaymentDialog;
import jakarta.validation.ConstraintViolationException;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class CartPanel extends JPanel implements Refreshable {

    private static final String BY_NAME = "Nombre";
    private static final String BY_CATEGORY = "Categoría";
    private static final String BY_PRICE = "Precio";
    private static final String NO_CATEGORY = "Sin categoría";

    private final ProductApi productApi;
    private final CartApi cartApi;
    private final PurchaseApi purchaseApi;
    private final CategoryApi categoryApi;

    private final JPanel grid = new JPanel();
    private final JLabel totalLabel = new JLabel("Total: S/ 0.00");
    private final JButton btnCheckout = new JButton("Finalizar compra");
    private final JComboBox<String> boxFilter = new JComboBox<>(new String[]{BY_NAME, BY_CATEGORY, BY_PRICE});
    private final JTextField txtSearch = new JTextField(20);

    private PaymentDialog paymentDialog;

    // datos cargados en el último refresh(); el buscador trabaja sobre ellos
    private CartResponse currentCart;                       // null si no se pudo cargar el carrito
    private Map<UUID, ProductResponse> products = new HashMap<>();
    private Map<UUID, String> categoryNames = new HashMap<>();

    public CartPanel(ProductApi productApi, CartApi cartApi, PurchaseApi purchaseApi, CategoryApi categoryApi) {
        this.productApi = productApi;
        this.cartApi = cartApi;
        this.purchaseApi = purchaseApi;
        this.categoryApi = categoryApi;

        setLayout(new BorderLayout());

        add(buildSearchBar(), BorderLayout.NORTH);

        grid.setLayout(new BoxLayout(grid, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(grid);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);

        totalLabel.putClientProperty("FlatLaf.styleClass", "h2");
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 12));
        btnCheckout.setEnabled(false);
        btnCheckout.addActionListener(e -> openCheckout());

        totalPanel.add(totalLabel);
        totalPanel.add(btnCheckout);
        add(totalPanel, BorderLayout.SOUTH);
    }

    private JPanel buildSearchBar() {
        txtSearch.putClientProperty("JTextField.placeholderText", "Buscar en tu carrito");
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
        try {
            currentCart = cartApi.getMyCart();
            products = loadProducts(currentCart);
            categoryNames = loadCategoryNames();
        } catch (DomainException e) {
            currentCart = null;
            products = new HashMap<>();
        }
        render();
    }

    private Map<UUID, ProductResponse> loadProducts(CartResponse cart) {
        Map<UUID, ProductResponse> map = new HashMap<>();
        for (CartItemResponse item : cart.items()) {
            ProductResponse product = findProduct(item.idProduct());
            if (product != null) {
                map.put(item.idProduct(), product);
            }
        }
        return map;
    }

    private Map<UUID, String> loadCategoryNames() {
        try {
            return categoryApi.findAll().stream()
                    .collect(Collectors.toMap(CategoryResponse::id, CategoryResponse::name, (a, b) -> a));
        } catch (DomainException e) {
            return new HashMap<>();      // los productos quedarán en "Sin categoría"
        }
    }

    private ProductResponse findProduct(UUID idProduct) {
        try {
            return productApi.findById(idProduct);
        } catch (DomainException e) {
            return null;   // producto eliminado del catálogo
        }
    }

    // ---------- pintado ----------

    private void render() {
        grid.removeAll();

        boolean hasItems = currentCart != null && !currentCart.items().isEmpty();
        // el total y el botón dependen del carrito completo, no del filtro
        totalLabel.setText(String.format("Total: S/ %,.2f", hasItems ? currentCart.total() : BigDecimal.ZERO));
        btnCheckout.setEnabled(hasItems);

        if (!hasItems) {
            grid.add(emptyMessage("Tu carrito está vacío"));
        } else {
            List<CartItemResponse> visible = filterItems(currentCart.items());
            if (visible.isEmpty()) {
                grid.add(emptyMessage("No hay productos que coincidan con la búsqueda"));
            } else {
                addSections(visible);
            }
        }

        grid.add(Box.createVerticalGlue());
        grid.revalidate();
        grid.repaint();
    }

    // una sección por categoría; las que no tienen productos no se crean
    private void addSections(List<CartItemResponse> items) {
        Map<String, List<CartItemResponse>> byCategory = items.stream()
                .collect(Collectors.groupingBy(this::categoryNameOf,
                        () -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER),
                        Collectors.toList()));

        List<CartItemResponse> uncategorized = byCategory.remove(NO_CATEGORY);   // va al final
        byCategory.forEach((name, list) -> grid.add(buildSection(name, list)));
        if (uncategorized != null) {
            grid.add(buildSection(NO_CATEGORY, uncategorized));
        }
    }

    private JPanel buildSection(String title, List<CartItemResponse> items) {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel header = new JLabel(title + " (" + items.size() + ")");
        header.putClientProperty("FlatLaf.styleClass", "h3");
        header.setBorder(BorderFactory.createEmptyBorder(12, 10, 4, 10));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(header);

        for (CartItemResponse item : items) {
            section.add(buildRow(item));
        }
        return section;
    }

    private CartItemRow buildRow(CartItemResponse item) {
        return new CartItemRow(item, products.get(item.idProduct()),
                id -> perform(() -> cartApi.addProduct(new AddProductToCartRequest(id, 1))),
                id -> perform(() -> cartApi.decreaseProduct(new DecreaseProductRequest(id, 1))),
                id -> perform(() -> cartApi.removeProduct(id)));
    }

    private JLabel emptyMessage(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        return label;
    }

    // ---------- búsqueda ----------

    private List<CartItemResponse> filterItems(List<CartItemResponse> items) {
        String query = txtSearch.getText().trim().toLowerCase().replace(',', '.');
        if (query.isEmpty()) {
            return items;
        }
        String field = String.valueOf(boxFilter.getSelectedItem());
        return items.stream().filter(i -> matches(i, field, query)).toList();
    }

    private boolean matches(CartItemResponse item, String field, String query) {
        return switch (field) {
            case BY_CATEGORY -> categoryNameOf(item).toLowerCase().contains(query);
            case BY_PRICE -> String.format(Locale.ROOT, "%.2f", item.unitPrice()).contains(query);
            default -> productNameOf(item).toLowerCase().contains(query);
        };
    }

    private String productNameOf(CartItemResponse item) {
        ProductResponse product = products.get(item.idProduct());
        return product != null ? product.name() : "Producto no disponible";
    }

    private String categoryNameOf(CartItemResponse item) {
        ProductResponse product = products.get(item.idProduct());
        if (product == null) {
            return NO_CATEGORY;
        }
        return categoryNames.getOrDefault(product.idCategory(), NO_CATEGORY);
    }

    // ---------- acciones (sin cambios) ----------

    // Ejecuta una acción del carrito, muestra el error si falla y siempre repinta
    private void perform(Runnable action) {
        try {
            action.run();
        } catch (DomainException | ConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "No se pudo actualizar el carrito", JOptionPane.WARNING_MESSAGE);
        }
        refresh();
    }

    private void openCheckout() {
        this.paymentDialog = new PaymentDialog((Frame) SwingUtilities.getWindowAncestor(this), true, purchaseApi);
        paymentDialog.setVisible(true);

        if (paymentDialog.isPaymentCompleted()) {
            refresh();
        }
    }

    @Override
    public String toString() {
        return "cart";
    }
}
