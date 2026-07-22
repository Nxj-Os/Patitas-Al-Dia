package Reportes;

import Controlador.SistemaData;
import Modelo.Paciente;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReporteTratamientos extends GeneradorPDF {

    public ReporteTratamientos() {
        super("Reporte de Tratamientos", "Estado actual de todos los tratamientos");
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        String[] columnas = {"Mascota", "Tratamiento", "Tiempo Estimado", "Fecha Inicio", "Tiempo Restante", "Estado"};
        float[] anchos = {14, 22, 14, 16, 16, 12};

        PdfPTable tabla = crearTabla(columnas, anchos);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        int contador = 0;
        int activos = 0;
        int terminados = 0;

        for (Paciente p : SistemaData.listaPacientes) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCelda(p.getNombreMascota(), esPar));
            tabla.addCell(crearCelda(p.getTratamiento().getNombreTratamiento(), esPar));
            tabla.addCell(crearCeldaCentrada(p.getTratamiento().getTiempoEstimado(), esPar));
            tabla.addCell(crearCeldaCentrada(sdf.format(new Date(p.getFechaInicio())), esPar));

            String tiempoRestante;
            if (p.isDadoDeAlta()) {
                tiempoRestante = "N/A";
            } else if (p.isTratamientoTerminado()) {
                tiempoRestante = "Completado";
                terminados++;
            } else {
                long tiempoEstimadoMs = (long) (p.getTratamiento().getTiempoEnHoras() * 3600000);
                long restante = (p.getFechaInicio() + tiempoEstimadoMs) - System.currentTimeMillis();
                long horas = restante / 3600000;
                long minutos = (restante % 3600000) / 60000;
                tiempoRestante = horas + "h " + minutos + "min";
                activos++;
            }

            tabla.addCell(crearCeldaCentrada(tiempoRestante, esPar));
            tabla.addCell(crearCeldaCentrada(p.getEstado(), esPar));
            contador++;
        }

        documento.add(tabla);

        Paragraph resumen = new Paragraph(
            "\nTotal de tratamientos: " + contador +
            " | En proceso: " + activos +
            " | Terminados: " + terminados, FONT_BODY);
        documento.add(resumen);
    }
}
