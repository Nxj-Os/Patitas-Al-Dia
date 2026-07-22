package Reportes;

import Controlador.SistemaData;
import Modelo.Canil;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;

public class ReporteCaniles extends GeneradorPDF {

    public ReporteCaniles() {
        super("Reporte de Caniles", "Estado del pabellón de caniles");
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        String[] columnas = {"N°", "Tamaño", "Disponible", "Paciente Actual", "Especialidad"};
        float[] anchos = {8, 12, 12, 25, 20};

        PdfPTable tabla = crearTabla(columnas, anchos);
        int ocupados = 0;
        int contador = 0;

        for (Canil c : SistemaData.pabellonCaniles) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCeldaCentrada(String.valueOf(c.getNumeroCanil()), esPar));
            tabla.addCell(crearCeldaCentrada(c.getTamano(), esPar));
            tabla.addCell(crearCeldaCentrada(c.isDisponible() ? "Sí" : "No", esPar));

            if (c.getPacienteActual() != null) {
                tabla.addCell(crearCelda(c.getPacienteActual().getNombreMascota(), esPar));
                tabla.addCell(crearCeldaCentrada(c.getPacienteActual().getEspecialidadRequerida(), esPar));
                ocupados++;
            } else {
                tabla.addCell(crearCelda("-", esPar));
                tabla.addCell(crearCeldaCentrada("-", esPar));
            }
            contador++;
        }

        documento.add(tabla);

        Paragraph resumen = new Paragraph(
            "\nTotal de caniles: 10 | Disponibles: " + (10 - ocupados) +
            " | Ocupados: " + ocupados, FONT_BODY);
        documento.add(resumen);

        Paragraph detalle = new Paragraph(
            "Distribución por tamaño: Grande (1-4) | Mediano (5-7) | Pequeño (8-10)", FONT_BODY);
        documento.add(detalle);
    }
}
