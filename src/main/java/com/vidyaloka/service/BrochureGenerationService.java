package com.vidyaloka.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.vidyaloka.model.Course;
import com.vidyaloka.model.Institution;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.awt.Color;
import java.net.URL;

@Service
public class BrochureGenerationService {

    public byte[] generateBrochure(Institution institution) throws DocumentException, IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, out);

        document.open();

        // Colors
        Color primaryColor = new Color(0, 42, 92); // #002a5c

        // Fonts
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 24, primaryColor);
        Font subtitleFont = FontFactory.getFont(FontFactory.HELVETICA, 16, Color.DARK_GRAY);
        Font sectionHeaderFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, primaryColor);
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12, Color.BLACK);
        Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.BLACK);
        Font whiteFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.WHITE);

        // 1. Cover Page
        addCoverPage(document, institution, titleFont, subtitleFont, primaryColor);

        document.newPage();

        // 2. About Section
        addSectionHeader(document, "About " + institution.getName(), sectionHeaderFont);
        document.add(new Paragraph("\n"));
        Paragraph desc = new Paragraph(institution.getDescription(), normalFont);
        desc.setAlignment(Element.ALIGN_JUSTIFIED);
        document.add(desc);

        document.add(new Paragraph("\n"));
        PdfPTable infoTable = new PdfPTable(2);
        infoTable.setWidthPercentage(100);
        infoTable.setSpacingBefore(10f);

        addInfoRow(infoTable, "Established Year", String.valueOf(institution.getEstablishedYear()), boldFont,
                normalFont);
        addInfoRow(infoTable, "Location", institution.getLocation(), boldFont, normalFont);
        addInfoRow(infoTable, "Institution Type", institution.getType().toString(), boldFont, normalFont);
        addInfoRow(infoTable, "Approved By", institution.getApprovedBy(), boldFont, normalFont);
        addInfoRow(infoTable, "Accreditation", institution.getAccreditation(), boldFont, normalFont);
        addInfoRow(infoTable, "Rating", institution.getRating() + " / 5.0", boldFont, normalFont);

        document.add(infoTable);

        // 3. Highlights
        if (institution.getHighestPackage() != null) {
            document.add(new Paragraph("\n"));
            addSectionHeader(document, "Placement Highlights", sectionHeaderFont);
            document.add(new Paragraph("\n"));

            PdfPTable highlightsTable = new PdfPTable(3);
            highlightsTable.setWidthPercentage(100);

            addHighlightBox(highlightsTable, "Highest Package", "INR " + institution.getHighestPackage() + " LPA",
                    primaryColor, whiteFont);
            addHighlightBox(highlightsTable, "Average Package", "INR " + institution.getAveragePackage() + " LPA",
                    primaryColor, whiteFont);
            addHighlightBox(highlightsTable, "Placement Rate", institution.getPlacementRate() + "%", primaryColor,
                    whiteFont);

            document.add(highlightsTable);
        }

        document.add(new Paragraph("\n"));

        // 4. Courses Section
        if (institution.getCourses() != null && !institution.getCourses().isEmpty()) {
            addSectionHeader(document, "Courses Offered", sectionHeaderFont);
            document.add(new Paragraph("\n"));

            PdfPTable courseTable = new PdfPTable(4);
            courseTable.setWidthPercentage(100);
            courseTable.setWidths(new float[] { 2f, 1f, 1f, 1.5f });
            courseTable.setHeaderRows(1);

            // Header
            addTableHeader(courseTable, "Course Name", whiteFont, primaryColor);
            addTableHeader(courseTable, "Duration", whiteFont, primaryColor);
            addTableHeader(courseTable, "Fees", whiteFont, primaryColor);
            addTableHeader(courseTable, "Eligibility", whiteFont, primaryColor);

            // Data
            for (Course course : institution.getCourses()) {
                addTableCell(courseTable, course.getName(), normalFont);
                addTableCell(courseTable, course.getDuration(), normalFont);
                addTableCell(courseTable, "Rs. " + course.getFees(), normalFont);
                addTableCell(courseTable, course.getEligibility(), normalFont);
            }

            document.add(courseTable);
        }

        // Footer branding on every page (optional, but good for "Shiksha" feel)
        // Ignoring complicated footer events for simplicity in this iteration

        document.close();
        return out.toByteArray();
    }

    private void addCoverPage(Document document, Institution institution, Font titleFont, Font subtitleFont,
            Color primaryColor) throws DocumentException {
        // Logo
        try {
            if (institution.getLogoUrl() != null && !institution.getLogoUrl().isEmpty()) {
                // Handle local or remote images. For simplicity, we assume URLs are accessible
                // or fallback.
                // In production, might need to handle local classpath images differently.
                Image logo = Image.getInstance(new URL(institution.getLogoUrl()));
                logo.scaleToFit(150, 150);
                logo.setAlignment(Element.ALIGN_CENTER);
                document.add(logo);
            }
        } catch (Exception e) {
            // Ignore if logo fails to load
            System.err.println("Failed to load logo: " + e.getMessage());
        }

        document.add(new Paragraph("\n\n"));

        Paragraph name = new Paragraph(institution.getName(), titleFont);
        name.setAlignment(Element.ALIGN_CENTER);
        document.add(name);

        document.add(new Paragraph("\n"));

        Paragraph loc = new Paragraph(institution.getLocation(), subtitleFont);
        loc.setAlignment(Element.ALIGN_CENTER);
        document.add(loc);

        document.add(new Paragraph("\n\n\n"));

        // Decorative Line
        // PdfContentByte canvas = writer.getDirectContent(); // Requires writer passed
        // down
        // Simple separator
        Paragraph line = new Paragraph("________________________________________", subtitleFont);
        line.setAlignment(Element.ALIGN_CENTER);
        document.add(line);

        document.add(new Paragraph("\n\n"));

        Paragraph brochureTitle = new Paragraph("OFFICIAL BROCHURE 2025",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.DARK_GRAY));
        brochureTitle.setAlignment(Element.ALIGN_CENTER);
        document.add(brochureTitle);

        document.add(new Paragraph("\n\n\n\n\n"));

        Paragraph branding = new Paragraph("Powered by Vidyaloka",
                FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 12, primaryColor));
        branding.setAlignment(Element.ALIGN_CENTER);
        document.add(branding);
    }

    private void addSectionHeader(Document document, String title, Font font) throws DocumentException {
        Paragraph p = new Paragraph(title, font);
        p.setSpacingAfter(10f);
        document.add(p);
        // Underline
        // document.add(new Paragraph("___________________"));
    }

    private void addInfoRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setPadding(5f);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : "N/A", valueFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        valueCell.setPadding(5f);
        table.addCell(valueCell);
    }

    private void addHighlightBox(PdfPTable table, String label, String value, Color bgColor, Font font) {
        PdfPCell cell = new PdfPCell();
        cell.setBackgroundColor(bgColor);
        cell.setPadding(15f);
        cell.setBorderWidth(0); // No border, just filled box
        // Add spacing via empty border? Table cells are tight.
        // Best to use a nested table or simple cell properties.

        Paragraph pLabel = new Paragraph(label, font);
        pLabel.setAlignment(Element.ALIGN_CENTER);

        Paragraph pValue = new Paragraph(value, font);
        pValue.setAlignment(Element.ALIGN_CENTER);

        cell.addElement(pLabel);
        cell.addElement(pValue);

        table.addCell(cell);
    }

    private void addTableHeader(PdfPTable table, String header, Font font, Color bgColor) {
        PdfPCell cell = new PdfPCell(new Phrase(header, font));
        cell.setBackgroundColor(bgColor);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(8f);
        table.addCell(cell);
    }

    private void addTableCell(PdfPTable table, String content, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(content != null ? content : "-", font));
        cell.setPadding(5f);
        table.addCell(cell);
    }
}
