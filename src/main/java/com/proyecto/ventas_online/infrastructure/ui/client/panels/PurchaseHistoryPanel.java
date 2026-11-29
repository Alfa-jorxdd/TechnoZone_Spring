package com.proyecto.ventas_online.infrastructure.ui.client.panels;

import com.proyecto.ventas_online.domain.exception.DomainException;
import com.proyecto.ventas_online.infrastructure.adapter.in.controllers.api.PurchaseApi;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseItemResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;
import com.proyecto.ventas_online.infrastructure.ui.Refreshable;
import jakarta.validation.ConstraintViolationException;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PurchaseHistoryPanel extends JPanel implements Refreshable {

    private static final String BY_METHOD = "Método de pago";
    private static final String BY_QUANTITY = "Cantidad";
    private static final String BY_DATE = "Fecha";

    private final PurchaseApi purchaseApi;

    private final JPanel list = new JPanel();
    private final JComboBox<String> boxFilter = new JComboBox<>(new String[]{BY_METHOD, BY_QUANTITY, BY_DATE});
    private final JTextField txtSearch = new JTextField(20);

    private List<PurchaseResponse> allPurchases = new ArrayList<>();

    public PurchaseHistoryPanel(PurchaseApi purchaseApi) {
        this.purchaseApi = purchaseApi;
        setLayout(new BorderLayout());

        add(buildSearchBar(), BorderLayout.NORTH);

        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        list.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(list, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel buildSearchBar() {
        txtSearch.putClientProperty("JTextField.placeholderText", "Buscar en tus compras");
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
            allPurchases = purchaseApi.getHistory();
        } catch (DomainException e) {
            allPurchases = new ArrayList<>();
        }
        render();
    }

    // ---------- pintado ----------

    private void render() {
        list.removeAll();

        List<PurchaseResponse> visible = filterPurchases();
        if (visible.isEmpty()) {
            list.add(emptyMessage(allPurchases.isEmpty()
                    ? "Aún no tienes compras"
                    : "No hay compras que coincidan con la búsqueda"));
        }
        for (PurchaseResponse purchase : visible) {
            list.add(new PurchaseCard(purchase, this::cancelPurchase));
            list.add(Box.createVerticalStrut(10));
        }

        list.revalidate();
        list.repaint();
    }

    private JLabel emptyMessage(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        return label;
    }

    // ---------- búsqueda ----------

    private List<PurchaseResponse> filterPurchases() {
        String query = txtSearch.getText().trim().toLowerCase();
        if (query.isEmpty()) {
            return allPurchases;
        }
        String field = String.valueOf(boxFilter.getSelectedItem());
        return allPurchases.stream().filter(p -> matches(p, field, query)).toList();
    }

    private boolean matches(PurchaseResponse purchase, String field, String query) {
        return switch (field) {
            case BY_QUANTITY -> String.valueOf(totalUnits(purchase)).equals(query);
            case BY_DATE -> PurchaseCard.dateText(purchase.createdAt()).contains(query);
            default -> PurchaseCard.methodText(purchase.paymentMethod()).toLowerCase().contains(query);
        };
    }

    private int totalUnits(PurchaseResponse purchase) {
        return purchase.items().stream().mapToInt(PurchaseItemResponse::quantity).sum();
    }

    // ---------- acción (sin cambios) ----------

    private void cancelPurchase(UUID idPurchase) {
        int answer = JOptionPane.showConfirmDialog(this,
                "¿Cancelar esta compra pendiente?", "Cancelar compra",
                JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;

        try {
            purchaseApi.cancel(idPurchase);
        } catch (DomainException | ConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "No se pudo cancelar", JOptionPane.WARNING_MESSAGE);
        }
        refresh();
    }

    @Override
    public String toString() {
        return "purchases";
    }
}