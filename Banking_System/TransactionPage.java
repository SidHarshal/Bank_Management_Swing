package Banking_System;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TransactionPage {

    JPanel panel;
    JTable table;
    DefaultTableModel model;
    AccountService accountService;

    JPanel mainPanel;
    CardLayout cl;

    TransactionPage(JPanel mainPanel, CardLayout cl) {
        this.mainPanel = mainPanel;
        this.cl = cl;

        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(230, 235, 245));

        accountService = new AccountService();

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(40, 75, 140));
        topPanel.setPreferredSize(new Dimension(0, 70));

        JLabel title = new JLabel("Transaction History");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JButton backBtn = new JButton("← Back");
        backBtn.setFocusPainted(false);
        backBtn.setForeground(new Color(40, 75, 140));
        backBtn.setBackground(Color.WHITE);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        backBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        backBtn.addActionListener(e -> cl.show(mainPanel, "dashboard"));

        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(backBtn, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(230, 235, 245));
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        wrapper.add(cardPanel, BorderLayout.CENTER);
        panel.add(wrapper, BorderLayout.CENTER);

        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.setColumnIdentifiers(new String[] { "Type", "Amount", "Date" });

        table = new JTable(model);

        table.setRowHeight(38);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setShowGrid(false);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(200, 215, 245));
        table.setSelectionForeground(Color.BLACK);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(40, 75, 140));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                JLabel c = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                c.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

                if (column == 1) {
                    c.setHorizontalAlignment(JLabel.RIGHT);
                } else if (column == 2) {
                    c.setHorizontalAlignment(JLabel.CENTER);
                } else {
                    c.setHorizontalAlignment(JLabel.LEFT);
                }

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(220, 230, 245) : Color.WHITE);

                    String type = table.getValueAt(row, 0).toString().toLowerCase();

                    if (type.contains("deposit") || type.contains("in")) {
                        c.setForeground(new Color(0, 130, 0));
                    } else {
                        c.setForeground(new Color(180, 0, 0));
                    }
                }

                return c;
            }
        };

        table.setDefaultRenderer(Object.class, renderer);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        cardPanel.add(scroll, BorderLayout.CENTER);
    }

    public void loadTransactions() {
        try {
            java.util.List<Object[]> data = accountService.getTransactions(LoginPage.CurrentuserId);

            model.setRowCount(0);

            for (Object[] row : data) {
                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refresh() {
        loadTransactions();
    }
}