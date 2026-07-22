package Reportes;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public abstract class GeneradorPDF {

    protected static final Font FONT_TITLE = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, new BaseColor(0, 150, 180));
    protected static final Font FONT_SUBTITLE = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL, BaseColor.GRAY);
    protected static final Font FONT_HEADER = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
    protected static final Font FONT_BODY = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, BaseColor.BLACK);
    protected static final Font FONT_FOOTER = new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, BaseColor.GRAY);

    protected static final BaseColor COLOR_HEADER_BG = new BaseColor(0, 150, 180);
    protected static final BaseColor COLOR_ROW_ALT = new BaseColor(240, 248, 255);

    protected String tituloReporte;
    protected String subtituloReporte;

    public GeneradorPDF(String tituloReporte, String subtituloReporte) {
        this.tituloReporte = tituloReporte;
        this.subtituloReporte = subtituloReporte;
    }

    public void generar() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar Reporte PDF");
            chooser.setFileFilter(new FileNameExtensionFilter("Archivos PDF (*.pdf)", "pdf"));
            chooser.setSelectedFile(new File(tituloReporte.replaceAll("\\s+", "_") + ".pdf"));

            int resultado = chooser.showSaveDialog(null);
            if (resultado != JFileChooser.APPROVE_OPTION) return;

            File archivo = chooser.getSelectedFile();
            if (!archivo.getName().toLowerCase().endsWith(".pdf")) {
                archivo = new File(archivo.getAbsolutePath() + ".pdf");
            }

            if (archivo.exists()) {
                int sobre = JOptionPane.showConfirmDialog(null,
                    "El archivo ya existe. ¿Desea sobrescribirlo?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
                if (sobre != JOptionPane.YES_OPTION) return;
            }

            Document documento = new Document(PageSize.A4, 30, 30, 40, 40);
            PdfWriter writer = PdfWriter.getInstance(documento, new FileOutputStream(archivo));
            writer.setPageEvent(new PaginaEventHandler());

            documento.open();
            agregarEncabezado(documento);
            agregarContenido(documento);
            agregarPie(documento);
            documento.close();

            JOptionPane.showMessageDialog(null,
                "Reporte generado correctamente:\n" + archivo.getAbsolutePath(),
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error al generar el reporte:\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    protected void agregarEncabezado(Document documento) throws DocumentException {
        Paragraph titulo = new Paragraph(tituloReporte, FONT_TITLE);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(5);
        documento.add(titulo);

        String fechaGeneracion = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        Paragraph subtitulo = new Paragraph(subtituloReporte + "\nFecha de generación: " + fechaGeneracion, FONT_SUBTITLE);
        subtitulo.setAlignment(Element.ALIGN_CENTER);
        subtitulo.setSpacingAfter(15);
        documento.add(subtitulo);

        LineSeparator separador = new LineSeparator();
        separador.setLineColor(new BaseColor(0, 150, 180));
        separador.setLineWidth(2);
        documento.add(new Chunk(separador));
        documento.add(new Paragraph("\n"));
    }

    protected abstract void agregarContenido(Document documento) throws DocumentException;

    protected void agregarPie(Document documento) throws DocumentException {
        Paragraph pie = new Paragraph("Patas Al Dia - Sistema de Gestión Veterinaria | Reporte generado automáticamente", FONT_FOOTER);
        pie.setAlignment(Element.ALIGN_CENTER);
        documento.add(pie);
    }

    protected PdfPTable crearTabla(String[] columnas, float[] anchos) throws DocumentException {
        PdfPTable tabla = new PdfPTable(columnas.length);
        tabla.setWidths(anchos);
        tabla.setWidthPercentage(100);
        tabla.setSpacingBefore(5);
        tabla.setSpacingAfter(10);

        for (String columna : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(columna, FONT_HEADER));
            celda.setBackgroundColor(COLOR_HEADER_BG);
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
            celda.setPadding(6);
            tabla.addCell(celda);
        }
        return tabla;
    }

    protected PdfPCell crearCelda(String texto, boolean esFilaPar) {
        PdfPCell celda = new PdfPCell(new Phrase(texto != null ? texto : "", FONT_BODY));
        if (esFilaPar) {
            celda.setBackgroundColor(COLOR_ROW_ALT);
        }
        celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
        celda.setPadding(5);
        return celda;
    }

    protected PdfPCell crearCeldaCentrada(String texto, boolean esFilaPar) {
        PdfPCell celda = crearCelda(texto, esFilaPar);
        celda.setHorizontalAlignment(Element.ALIGN_CENTER);
        return celda;
    }

    private class PaginaEventHandler extends PdfPageEventHelper {
        @Override
        public void onEndPage(PdfWriter writer, Document document) {
            try {
                PdfContentByte cb = writer.getDirectContent();
                cb.saveState();

                float textoY = 20;
                String textoPagina = "Página " + writer.getPageNumber();
                cb.beginText();
                cb.setFontAndSize(BaseFont.createFont(), 8);
                cb.setGrayFill(0.5f);
                cb.showTextAligned(PdfContentByte.ALIGN_CENTER, textoPagina,
                    document.getPageSize().getWidth() / 2, textoY, 0);
                cb.endText();

                cb.restoreState();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
