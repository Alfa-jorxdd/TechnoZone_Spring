package com.proyecto.ventas_online.infrastructure.ui.client.panels;

import com.proyecto.ventas_online.domain.model.PaymentMethod;
import com.proyecto.ventas_online.domain.model.PaymentStatus;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseItemResponse;
import com.proyecto.ventas_online.infrastructure.dto.purchase.PurchaseResponse;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.function.Consumer;

public class PurchaseCard extends JPanel {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public PurchaseCard(PurchaseResponse purchase, Consumer<UUID> onCancel) {
        setLayout(new BorderLayout(0, 8));
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIManager.getColor("Component.borderColor")),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        add(buildHeader(purchase), BorderLayout.NORTH);
        add(buildItems(purchase), BorderLayout.CENTER);
        add(buildFooter(purchase, onCancel), BorderLayout.SOUTH);
    }

    @Override
    public Dimension getMaximumSize() {
        return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
    }

    private JPanel buildHeader(PurchaseResponse p) {
        JLabel date = new JLabel(dateText(p.createdAt()) + "  ·  " + methodText(p.paymentMethod()));
        date.putClientProperty("FlatLaf.styleClass", "semibold");

        JLabel status = new JLabel(statusText(p.status()));
        status.putClientProperty("FlatLaf.styleClass", "semibold");
        status.setForeground(statusColor(p.status()));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(date, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);
        return header;
    }

    private JPanel buildItems(PurchaseResponse p) {
        JPanel items = new JPanel(new GridLayout(0, 1, 0, 2));
        items.setOpaque(false);

        for (PurchaseItemResponse item : p.items()) {
            JPanel row = new JPanel(new BorderLayout());
            row.setOpaque(false);
            row.add(new JLabel(item.quantity() + " x " + item.productName()), BorderLayout.WEST);
            row.add(new JLabel(money(item.subtotal())), BorderLayout.EAST);
            items.add(row);
        }
        return items;
    }

    private JPanel buildFooter(PurchaseResponse p, Consumer<UUID> onCancel) {
        JLabel total = new JLabel("Total: " + money(p.total()));
        total.putClientProperty("FlatLaf.styleClass", "h4");

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0,
                UIManager.getColor("Component.borderColor")));
        footer.add(total, BorderLayout.EAST);

        if (p.status() == PaymentStatus.PENDING_APPROVAL) {
            JButton cancel = new JButton("Cancelar compra");
            cancel.addActionListener(e -> onCancel.accept(p.idPurchase()));
            footer.add(cancel, BorderLayout.WEST);
        }
        return footer;
    }

    private String money(BigDecimal value) {
        return String.format("S/ %,.2f", value);
    }

    // estáticos y de paquete: los usa también PurchaseHistoryPanel para filtrar
    static String dateText(LocalDateTime date) {
        return date.format(DATE);
    }

    static String methodText(PaymentMethod method) {
        return switch (method) {
            case PAYPAL -> "PayPal";
            case YAPE -> "Yape";
            default -> method.name();
        };
    }

    private String statusText(PaymentStatus status) {
        return switch (status) {
            case COMPLETED -> "Pagada";
            case PENDING_APPROVAL -> "Pendiente";
            case FAILED -> "Fallida";
            case CANCELLED -> "Cancelada";
        };
    }

    private Color statusColor(PaymentStatus status) {
        return switch (status) {
            case COMPLETED -> UIManager.getColor("Actions.Green");
            case PENDING_APPROVAL -> UIManager.getColor("Actions.Yellow");
            case FAILED -> UIManager.getColor("Actions.Red");
            case CANCELLED -> UIManager.getColor("Actions.Grey");
        };
    }
}
