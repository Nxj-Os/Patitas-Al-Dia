package Reportes;

import Controlador.SistemaData;
import Modelo.Paciente;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ReporteAltas extends GeneradorPDF {

    private ArrayList<Paciente> pacientesAltas;

    public ReporteAltas() {
        super("Reporte de Altas Médicas", "Pacientes dados de alta");
        this.pacientesAltas = new ArrayList<>();
        for (Paciente p : SistemaData.listaPacientes) {
            if (p.isDadoDeAlta()) {
                pacientesAltas.add(p);
            }
        }
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        if (pacientesAltas.isEmpty()) {
            documento.add(new Paragraph("No hay pacientes dados de alta aún.", FONT_BODY));
            return;
        }

        String[] columnas = {"Mascota", "Especie", "Dueño", "DNI", "Tratamiento", "Doctor", "Canil"};
        float[] anchos = {14, 10, 16, 12, 22, 16, 8};

        PdfPTable tabla = crearTabla(columnas, anchos);
        int contador = 0;

        for (Paciente p : pacientesAltas) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCelda(p.getNombreMascota(), esPar));
            tabla.addCell(crearCeldaCentrada(p.getEspecie(), esPar));
            tabla.addCell(crearCelda(p.getDueno().getNombre(), esPar));
            tabla.addCell(crearCeldaCentrada(p.getDueno().getDni(), esPar));
            tabla.addCell(crearCelda(p.getTratamiento().toString(), esPar));
            tabla.addCell(crearCelda(p.getDoctorAsignado(), esPar));
            tabla.addCell(crearCeldaCentrada(
                p.getNumeroCanilAsignado() > 0 ? String.valueOf(p.getNumeroCanilAsignado()) : "-", esPar));
            contador++;
        }

        documento.add(tabla);

        Paragraph resumen = new Paragraph(
            "\nTotal de altas otorgadas: " + pacientesAltas.size(), FONT_BODY);
        documento.add(resumen);
    }
}
