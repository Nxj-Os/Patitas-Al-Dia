package Modelo;

public class Tratamiento {
    private String nombreTratamiento;
    private String tiempoEstimado;

    public Tratamiento(String nombreTratamiento, String tiempoEstimado) {
        this.nombreTratamiento = nombreTratamiento;
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getNombreTratamiento() { return nombreTratamiento; }
    public void setNombreTratamiento(String nombreTratamiento) { this.nombreTratamiento = nombreTratamiento; }

    public String getTiempoEstimado() { return tiempoEstimado; }
    public void setTiempoEstimado(String tiempoEstimado) { this.tiempoEstimado = tiempoEstimado; }

    public double getTiempoEnHoras() {
        String lower = tiempoEstimado.toLowerCase();
        if (lower.contains("minuto")) {
            double minutos = Double.parseDouble(lower.replaceAll("[^0-9.]", ""));
            return minutos / 60.0;
        }
        double valor = Double.parseDouble(lower.replaceAll("[^0-9.]", ""));
        return valor;
    }

    @Override
    public String toString() {
        return nombreTratamiento + " (" + tiempoEstimado + ")";
    }
}
