package Modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ObservacionClinica {
    private long fechaHora;
    private String autor;
    private double temperatura;
    private double peso;
    private String notas;

    public ObservacionClinica(long fechaHora, String autor, double temperatura,
                              double peso, String notas) {
        this.fechaHora = fechaHora;
        this.autor = autor;
        this.temperatura = temperatura;
        this.peso = peso;
        this.notas = notas;
    }

    public long getFechaHora() { return fechaHora; }
    public void setFechaHora(long fechaHora) { this.fechaHora = fechaHora; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return sdf.format(new Date(fechaHora)) + " - T:" + temperatura + "C, P:" + peso + "kg";
    }
}
