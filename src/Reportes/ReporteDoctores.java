package Reportes;

import Controlador.SistemaData;
import Modelo.Doctor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;

public class ReporteDoctores extends GeneradorPDF {

    public ReporteDoctores() {
        super("Reporte de Doctores", "Lista completa de doctores y su carga de trabajo");
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        if (SistemaData.listaDoctores.isEmpty()) {
            documento.add(new Paragraph("No hay doctores registrados.", FONT_BODY));
            return;
        }

        String[] columnas = {"DNI", "Nombre", "Especialidad", "Turno", "Colegiatura", "Cola", "Pacientes"};
        float[] anchos = {10, 20, 15, 10, 14, 8, 23};

        PdfPTable tabla = crearTabla(columnas, anchos);
        int contador = 0;

        for (Doctor d : SistemaData.listaDoctores) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCeldaCentrada(d.getDni(), esPar));
            tabla.addCell(crearCelda(d.getNombre(), esPar));
            tabla.addCell(crearCeldaCentrada(d.getEspecialidad(), esPar));
            tabla.addCell(crearCeldaCentrada(d.getTurno(), esPar));
            tabla.addCell(crearCeldaCentrada(d.getNroColegiatura(), esPar));
            tabla.addCell(crearCeldaCentrada(String.valueOf(d.getTamanoCola()), esPar));

            StringBuilder pacientes = new StringBuilder();
            for (Modelo.Paciente p : d.getColaPacientes()) {
                if (pacientes.length() > 0) pacientes.append(", ");
                pacientes.append(p.getNombreMascota());
            }
            tabla.addCell(crearCelda(pacientes.length() > 0 ? pacientes.toString() : "-", esPar));
            contador++;
        }

        documento.add(tabla);

        int totalActivos = 0;
        for (Doctor d : SistemaData.listaDoctores) {
            if (d.getTamanoCola() > 0) totalActivos++;
        }

        Paragraph resumen = new Paragraph(
            "\nTotal de doctores: " + SistemaData.listaDoctores.size() +
            " | Doctores con pacientes: " + totalActivos, FONT_BODY);
        resumen.setAlignment(com.itextpdf.text.Element.ALIGN_LEFT);
        documento.add(resumen);
    }
}
