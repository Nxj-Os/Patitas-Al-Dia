package Reportes;

import Controlador.SistemaData;
import Modelo.Canil;
import Modelo.Doctor;
import Modelo.Paciente;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import java.util.HashMap;
import java.util.Map;

public class ReporteEstadistico extends GeneradorPDF {

    public ReporteEstadistico() {
        super("Reporte Estadístico", "Dashboard de estadísticas del sistema");
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        int totalPacientes = SistemaData.listaPacientes.size();
        int activos = 0;
        int dadosDeAlta = 0;
        int tratamientosTerminados = 0;

        for (Paciente p : SistemaData.listaPacientes) {
            if (p.isDadoDeAlta()) {
                dadosDeAlta++;
            } else if (p.isTratamientoTerminado()) {
                tratamientosTerminados++;
            } else {
                activos++;
            }
        }

        Paragraph titulo1 = new Paragraph("RESUMEN GENERAL", new com.itextpdf.text.Font(
            com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD,
            new com.itextpdf.text.BaseColor(0, 150, 180)));
        titulo1.setSpacingAfter(10);
        documento.add(titulo1);

        String[] colResumen = {"Métrica", "Cantidad"};
        float[] anchResumen = {60, 40};
        PdfPTable tablaResumen = crearTabla(colResumen, anchResumen);

        tablaResumen.addCell(crearCelda("Total de pacientes registrados", true));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(totalPacientes), true));
        tablaResumen.addCell(crearCelda("Pacientes en tratamiento (activos)", false));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(activos), false));
        tablaResumen.addCell(crearCelda("Tratamientos terminados (pendiente alta)", true));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(tratamientosTerminados), true));
        tablaResumen.addCell(crearCelda("Pacientes dados de alta", false));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(dadosDeAlta), false));
        tablaResumen.addCell(crearCelda("Total de doctores", true));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(SistemaData.listaDoctores.size()), true));

        int ocupados = 0;
        for (Canil c : SistemaData.pabellonCaniles) {
            if (!c.isDisponible()) ocupados++;
        }
        tablaResumen.addCell(crearCelda("Caniles ocupados", false));
        tablaResumen.addCell(crearCeldaCentrada(ocupados + " / 10", false));
        tablaResumen.addCell(crearCelda("Caniles disponibles", true));
        tablaResumen.addCell(crearCeldaCentrada(String.valueOf(10 - ocupados), true));

        documento.add(tablaResumen);
        documento.add(new Paragraph("\n"));

        Paragraph titulo2 = new Paragraph("PACIENTES POR ESPECIE", new com.itextpdf.text.Font(
            com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD,
            new com.itextpdf.text.BaseColor(0, 150, 180)));
        titulo2.setSpacingAfter(10);
        documento.add(titulo2);

        Map<String, Integer> porEspecie = new HashMap<>();
        for (Paciente p : SistemaData.listaPacientes) {
            porEspecie.merge(p.getEspecie(), 1, Integer::sum);
        }

        String[] colEspecie = {"Especie", "Cantidad", "Porcentaje"};
        float[] anchEspecie = {40, 30, 30};
        PdfPTable tablaEspecie = crearTabla(colEspecie, anchEspecie);
        int idx = 0;
        for (Map.Entry<String, Integer> entry : porEspecie.entrySet()) {
            boolean esPar = idx % 2 == 0;
            String porcentaje = totalPacientes > 0 ?
                String.format("%.1f%%", (entry.getValue() * 100.0 / totalPacientes)) : "0%";
            tablaEspecie.addCell(crearCelda(entry.getKey(), esPar));
            tablaEspecie.addCell(crearCeldaCentrada(String.valueOf(entry.getValue()), esPar));
            tablaEspecie.addCell(crearCeldaCentrada(porcentaje, esPar));
            idx++;
        }
        if (porEspecie.isEmpty()) {
            tablaEspecie.addCell(crearCelda("Sin datos", true));
            tablaEspecie.addCell(crearCeldaCentrada("-", true));
            tablaEspecie.addCell(crearCeldaCentrada("-", true));
        }
        documento.add(tablaEspecie);
        documento.add(new Paragraph("\n"));

        Paragraph titulo3 = new Paragraph("PACIENTES POR TRATAMIENTO", new com.itextpdf.text.Font(
            com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD,
            new com.itextpdf.text.BaseColor(0, 150, 180)));
        titulo3.setSpacingAfter(10);
        documento.add(titulo3);

        Map<String, Integer> porTratamiento = new HashMap<>();
        for (Paciente p : SistemaData.listaPacientes) {
            porTratamiento.merge(p.getTratamiento().getNombreTratamiento(), 1, Integer::sum);
        }

        String[] colTratamiento = {"Tratamiento", "Cantidad", "Porcentaje"};
        float[] anchTratamiento = {45, 25, 30};
        PdfPTable tablaTratamiento = crearTabla(colTratamiento, anchTratamiento);
        idx = 0;
        for (Map.Entry<String, Integer> entry : porTratamiento.entrySet()) {
            boolean esPar = idx % 2 == 0;
            String porcentaje = totalPacientes > 0 ?
                String.format("%.1f%%", (entry.getValue() * 100.0 / totalPacientes)) : "0%";
            tablaTratamiento.addCell(crearCelda(entry.getKey(), esPar));
            tablaTratamiento.addCell(crearCeldaCentrada(String.valueOf(entry.getValue()), esPar));
            tablaTratamiento.addCell(crearCeldaCentrada(porcentaje, esPar));
            idx++;
        }
        if (porTratamiento.isEmpty()) {
            tablaTratamiento.addCell(crearCelda("Sin datos", true));
            tablaTratamiento.addCell(crearCeldaCentrada("-", true));
            tablaTratamiento.addCell(crearCeldaCentrada("-", true));
        }
        documento.add(tablaTratamiento);
        documento.add(new Paragraph("\n"));

        Paragraph titulo4 = new Paragraph("DOCTORES POR ESPECIALIDAD", new com.itextpdf.text.Font(
            com.itextpdf.text.Font.FontFamily.HELVETICA, 14, com.itextpdf.text.Font.BOLD,
            new com.itextpdf.text.BaseColor(0, 150, 180)));
        titulo4.setSpacingAfter(10);
        documento.add(titulo4);

        Map<String, Integer> porEspecialidad = new HashMap<>();
        for (Doctor d : SistemaData.listaDoctores) {
            porEspecialidad.merge(d.getEspecialidad(), 1, Integer::sum);
        }

        String[] colEspecialidad = {"Especialidad", "Doctores", "Pacientes en cola"};
        float[] anchEspecialidad = {35, 25, 40};
        PdfPTable tablaEspecialidad = crearTabla(colEspecialidad, anchEspecialidad);
        idx = 0;
        for (Map.Entry<String, Integer> entry : porEspecialidad.entrySet()) {
            boolean esPar = idx % 2 == 0;
            int pacientesEnCola = 0;
            for (Doctor d : SistemaData.listaDoctores) {
                if (d.getEspecialidad().equals(entry.getKey())) {
                    pacientesEnCola += d.getTamanoCola();
                }
            }
            tablaEspecialidad.addCell(crearCelda(entry.getKey(), esPar));
            tablaEspecialidad.addCell(crearCeldaCentrada(String.valueOf(entry.getValue()), esPar));
            tablaEspecialidad.addCell(crearCeldaCentrada(String.valueOf(pacientesEnCola), esPar));
            idx++;
        }
        if (porEspecialidad.isEmpty()) {
            tablaEspecialidad.addCell(crearCelda("Sin datos", true));
            tablaEspecialidad.addCell(crearCeldaCentrada("-", true));
            tablaEspecialidad.addCell(crearCeldaCentrada("-", true));
        }
        documento.add(tablaEspecialidad);
    }
}
