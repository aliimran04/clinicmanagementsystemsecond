package view;

import controller.PatientController;

import model.Invoice;
import model.Patient;
import utils.PdfGenerator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class InvoiceForm extends JPanel {

    private JComboBox<Patient> cbPatient;
    private JTextField txtServiceFee;
    private JLabel lblTax, lblTotal;

    private final Color BG_APP = new Color(245,247,250);
    private final Color BTN_PRIMARY = new Color(0,120,215);

    public InvoiceForm() {
        setLayout(new BorderLayout());
        setBackground(BG_APP);

        add(buildCenterWrapper(), BorderLayout.CENTER);
    }

    /* ================= CENTER WRAPPER ================= */
    private JPanel buildCenterWrapper() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG_APP);

        JPanel card = buildCard();
        wrapper.add(card);

        return wrapper;
    }

    /* ================= CARD ================= */
    private JPanel buildCard() {
        JPanel card = new JPanel(new BorderLayout(10,10));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(25,30,25,30));
        card.setPreferredSize(new Dimension(480, 420));

        card.add(buildTitle(), BorderLayout.NORTH);
        card.add(buildForm(), BorderLayout.CENTER);
        card.add(buildButtons(), BorderLayout.SOUTH);

        return card;
    }

    /* ================= TITLE ================= */
    private JLabel buildTitle() {
        JLabel lbl = new JLabel("Invoice");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl.setForeground(new Color(30,30,30));
        return lbl;
    }

    /* ================= FORM ================= */
    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10,10,10,10);
        c.fill = GridBagConstraints.HORIZONTAL;

        cbPatient = new JComboBox<>();
        txtServiceFee = new JTextField();
        lblTax = new JLabel("RM 0.00");
        lblTotal = new JLabel("RM 0.00");

        loadPatients();

        int row = 0;
        addRow(panel, c, row++, "Patient", cbPatient);
        addRow(panel, c, row++, "Consultation Fee", new JLabel("RM 20.00"));
        addRow(panel, c, row++, "Service Fee (RM)", txtServiceFee);
        addRow(panel, c, row++, "Tax (6%)", lblTax);
        addRow(panel, c, row++, "Total", lblTotal);

        txtServiceFee.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                previewTotal();
            }
        });

        return panel;
    }

    private void addRow(JPanel panel, GridBagConstraints c, int y, String label, Component field) {
        c.gridx = 0; c.gridy = y; c.weightx = 0;
        panel.add(new JLabel(label), c);

        c.gridx = 1; c.weightx = 1;
        panel.add(field, c);
    }

    /* ================= BUTTON ================= */
    private JPanel buildButtons() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setBackground(Color.WHITE);

        JButton btn = new JButton("Print Receipt");
        btn.setBackground(BTN_PRIMARY);
        btn.setForeground(Color.blue);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);

        btn.addActionListener(e -> generateInvoice());

        panel.add(btn);
        return panel;
    }

    /* ================= DATA ================= */
    private void loadPatients() {
        ArrayList<Patient> list = PatientController.searchPatients("");
        for (Patient p : list) cbPatient.addItem(p);
    }

    private void previewTotal() {
        try {
            double service = Double.parseDouble(txtServiceFee.getText());
            double subtotal = Invoice.CONSULTATION_FEE + service;
            double tax = subtotal * 0.06;
            lblTax.setText(String.format("RM %.2f", tax));
            lblTotal.setText(String.format("RM %.2f", subtotal + tax));
        } catch (Exception e) {
            lblTax.setText("RM 0.00");
            lblTotal.setText("RM 0.00");
        }
    }

    /* ================= ACTION ================= */
    private void generateInvoice() {
        try {
            Patient p = (Patient) cbPatient.getSelectedItem();
            if (p == null) throw new Exception("Please select patient");

            double serviceFee = Double.parseDouble(txtServiceFee.getText());

            Invoice invoice = new Invoice(
                    p.getId(),
                    p.getName(),
                    serviceFee
            );

            PdfGenerator.generate(invoice);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid service fee",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
