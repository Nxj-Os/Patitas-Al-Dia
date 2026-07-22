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

public class ReportePacientes extends GeneradorPDF {

    private ArrayList<Paciente> pacientes;
    private String filtroEspecie;
    private String filtroEstado;

    public ReportePacientes() {
        super("Reporte de Pacientes", "Lista completa de pacientes registrados");
        this.pacientes = new ArrayList<>(SistemaData.listaPacientes);
        this.filtroEspecie = null;
        this.filtroEstado = null;
    }

    public ReportePacientes(String filtroEspecie, String filtroEstado) {
        super("Reporte de Pacientes", "Pacientes filtrados");
        this.pacientes = new ArrayList<>();
        this.filtroEspecie = filtroEspecie;
        this.filtroEstado = filtroEstado;

        for (Paciente p : SistemaData.listaPacientes) {
            boolean cumpleEspecie = (filtroEspecie == null || filtroEspecie.isEmpty() ||
                filtroEspecie.equals("Todos") || p.getEspecie().equalsIgnoreCase(filtroEspecie));
            boolean cumpleEstado = (filtroEstado == null || filtroEstado.isEmpty() ||
                filtroEstado.equals("Todos") || p.getEstado().equalsIgnoreCase(filtroEstado));

            if (cumpleEspecie && cumpleEstado) {
                pacientes.add(p);
            }
        }

        if (filtroEspecie != null && !filtroEspecie.isEmpty() && !filtroEspecie.equals("Todos")) {
            this.subtituloReporte = "Filtro: Especie = " + filtroEspecie;
        }
        if (filtroEstado != null && !filtroEstado.isEmpty() && !filtroEstado.equals("Todos")) {
            this.subtituloReporte += (this.subtituloReporte.equals("Pacientes filtrados") ? "" : " | ") +
                "Estado = " + filtroEstado;
        }
    }

    @Override
    protected void agregarContenido(Document documento) throws DocumentException {
        if (pacientes.isEmpty()) {
            documento.add(new Paragraph("No se encontraron pacientes con los filtros especificados.", FONT_BODY));
            return;
        }

        String[] columnas = {"Mascota", "Especie", "Edad", "Dueño", "DNI", "Tratamiento", "Doctor", "Canil", "Estado"};
        float[] anchos = {12, 10, 6, 14, 10, 18, 15, 6, 10};

        PdfPTable tabla = crearTabla(columnas, anchos);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        int contador = 0;

        for (Paciente p : pacientes) {
            boolean esPar = contador % 2 == 0;
            tabla.addCell(crearCelda(p.getNombreMascota(), esPar));
            tabla.addCell(crearCeldaCentrada(p.getEspecie(), esPar));
            tabla.addCell(crearCeldaCentrada(String.valueOf(p.getEdad()), esPar));
            tabla.addCell(crearCelda(p.getDueno().getNombre(), esPar));
            tabla.addCell(crearCeldaCentrada(p.getDueno().getDni(), esPar));
            tabla.addCell(crearCelda(p.getTratamiento().toString(), esPar));
            tabla.addCell(crearCelda(p.getDoctorAsignado(), esPar));
            tabla.addCell(crearCeldaCentrada(
                p.getNumeroCanilAsignado() > 0 ? String.valueOf(p.getNumeroCanilAsignado()) : "-", esPar));
            tabla.addCell(crearCeldaCentrada(p.getEstado(), esPar));
            contador++;
        }

        documento.add(tabla);

        Paragraph resumen = new Paragraph(
            "\nTotal de pacientes: " + pacientes.size(), FONT_BODY);
        resumen.setAlignment(com.itextpdf.text.Element.ALIGN_LEFT);
        documento.add(resumen);
    }
}
