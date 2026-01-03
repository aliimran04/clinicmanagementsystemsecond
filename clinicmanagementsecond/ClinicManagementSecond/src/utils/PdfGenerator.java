package utils;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.io.font.constants.StandardFonts;
import model.Invoice;
import com.itextpdf.layout.properties.Property; // Add this import at the top

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileOutputStream;

public class PdfGenerator {

    public static void generate(Invoice invoice) {
        // 1. Setup the File Chooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Save Location");
        
        // Set a default filename
        String defaultName = "Invoice_" + invoice.getPatientName() + ".pdf";
        fileChooser.setSelectedFile(new File(defaultName));

        // 2. Show the Save Dialog
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            String dest = fileToSave.getAbsolutePath();

            // Ensure the file ends with .pdf
            if (!dest.toLowerCase().endsWith(".pdf")) {
                dest += ".pdf";
            }

            // 3. Generate the PDF at the chosen path
            try {
                PdfWriter writer = new PdfWriter(new FileOutputStream(dest));
                PdfDocument pdf = new PdfDocument(writer);
                Document doc = new Document(pdf);

                PdfFont bold = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
                
                // Content
                doc.add(new Paragraph("CLINIC INVOICE")
                    .setFont(bold)
                    .setFontSize(20)
                    .setMarginBottom(20));

                Table table = new Table(UnitValue.createPercentArray(new float[]{4, 6}));
                table.useAllAvailableWidth();

                // Adding rows with the helper method
                addRow(table, "Patient ID", String.valueOf(invoice.getPatientId()), false);
                addRow(table, "Patient Name", invoice.getPatientName(), false);
                addRow(table, "Consultation Fee", "RM " + String.format("%.2f", invoice.getConsultationFee()), false);
                addRow(table, "Service Fee", "RM " + String.format("%.2f", invoice.getServiceFee()), false);
                addRow(table, "Tax (6%)", "RM " + String.format("%.2f", invoice.getTax()), false);
                addRow(table, "TOTAL", "RM " + String.format("%.2f", invoice.getTotal()), true);

                doc.add(table);
                doc.close();

                JOptionPane.showMessageDialog(null, "Invoice saved successfully at:\n" + dest);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error saving PDF: " + e.getMessage());
            }
        }
    }

    private static void addRow(Table table, String label, String value, boolean isBold) {
        Paragraph pLabel = new Paragraph(label);
        Paragraph pValue = new Paragraph(value);
        
        if (isBold) {
            try {
                // Manually create and set the bold font to avoid the undefined setBold() method
                PdfFont boldFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
                pLabel.setFont(boldFont);
                pValue.setFont(boldFont);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        Cell labelCell = new Cell().add(pLabel);
        Cell valueCell = new Cell().add(pValue).setTextAlignment(TextAlignment.RIGHT);
        
        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}