package Reportes;

import Modelo.ObservacionClinica;
import Modelo.Paciente;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReporteObservaciones extends GeneradorPDF {

    private Paciente paciente;

    public ReporteObservaciones(Paciente paciente) {
        super("Reporte de Observaciones Clinicas",
              "Historial clinico de " + paciente.getNombreMascota() +
              " - " + paciente.getDueno().getNombre());
        this.paciente = paciente;
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        Paragraph infoPaciente = new Paragraph(
            "Paciente: " + paciente.getNombreMascota() +
            " | Especie: " + paciente.getEspecie() +
            " | Edad: " + paciente.getEdad() + " anios" +
            "\nDoctor: " + paciente.getDoctorAsignado() +
            " | Estado: " + paciente.getEstado() +
            " | Tratamiento: " + paciente.getTratamiento().toString(), FONT_BODY);
        infoPaciente.setSpacingAfter(10);
        documento.add(infoPaciente);

        if (paciente.getObservaciones().isEmpty()) {
            documento.add(new Paragraph("No hay observaciones clinicas registradas para este paciente.", FONT_BODY));
            return;
        }

        String[] columnas = {"Fecha/Hora", "Autor", "Temp (C)", "Peso (kg)", "Notas"};
        float[] anchos = {18, 18, 12, 12, 40};

        PdfPTable tabla = crearTabla(columnas, anchos);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        int contador = 0;

        for (ObservacionClinica obs : paciente.getObservaciones()) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCeldaCentrada(sdf.format(new Date(obs.getFechaHora())), esPar));
            tabla.addCell(crearCelda(obs.getAutor(), esPar));
            tabla.addCell(crearCeldaCentrada(String.format("%.1f", obs.getTemperatura()), esPar));
            tabla.addCell(crearCeldaCentrada(String.format("%.2f", obs.getPeso()), esPar));
            tabla.addCell(crearCelda(obs.getNotas() != null ? obs.getNotas() : "", esPar));
            contador++;
        }

        documento.add(tabla);

        Paragraph resumen = new Paragraph(
            "\nTotal de observaciones: " + contador, FONT_BODY);
        resumen.setAlignment(com.itextpdf.text.Element.ALIGN_LEFT);
        documento.add(resumen);
    }
}
