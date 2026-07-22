package Modelo;

import java.util.ArrayList;

public class Paciente {
    private String nombreMascota;
    private String especie;
    private int edad;
    private boolean dadoDeAlta;
    private Dueno dueno;
    private Tratamiento tratamiento;
    private int numeroCanilAsignado;
    private String doctorAsignado;
    private String especialidadRequerida;
    private long fechaInicio;
    private ArrayList<ObservacionClinica> observaciones = new ArrayList<>();

    public Paciente(String nombreMascota, String especie, int edad, Dueno dueno, Tratamiento tratamiento) {
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.edad = edad;
        this.dadoDeAlta = false;
        this.dueno = dueno;
        this.tratamiento = tratamiento;
        this.numeroCanilAsignado = -1;
        this.doctorAsignado = "";
        this.especialidadRequerida = "";
        this.fechaInicio = System.currentTimeMillis();
    }

    public String getNombreMascota() { return nombreMascota; }
    public String getEspecie() { return especie; }
    public int getEdad() { return edad; }
    public boolean isDadoDeAlta() { return dadoDeAlta; }
    public void setDadoDeAlta(boolean dadoDeAlta) { this.dadoDeAlta = dadoDeAlta; }
    public Dueno getDueno() { return dueno; }
    public Tratamiento getTratamiento() { return tratamiento; }
    public int getNumeroCanilAsignado() { return numeroCanilAsignado; }
    public void setNumeroCanilAsignado(int numeroCanilAsignado) { this.numeroCanilAsignado = numeroCanilAsignado; }
    public String getDoctorAsignado() { return doctorAsignado; }
    public void setDoctorAsignado(String doctorAsignado) { this.doctorAsignado = doctorAsignado; }
    public String getEspecialidadRequerida() { return especialidadRequerida; }
    public void setEspecialidadRequerida(String especialidadRequerida) { this.especialidadRequerida = especialidadRequerida; }
    public long getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(long fechaInicio) { this.fechaInicio = fechaInicio; }

    public ArrayList<ObservacionClinica> getObservaciones() { return observaciones; }
    public void setObservaciones(ArrayList<ObservacionClinica> observaciones) { this.observaciones = observaciones; }
    public void addObservacion(ObservacionClinica obs) { this.observaciones.add(obs); }

    public boolean isTratamientoTerminado() {
        long tiempoEstimadoMs = (long) (tratamiento.getTiempoEnHoras() * 3600000);
        return System.currentTimeMillis() >= (fechaInicio + tiempoEstimadoMs);
    }

    public String getEstado() {
        if (dadoDeAlta) return "DADO DE ALTA";
        if (isTratamientoTerminado()) return "TERMINADO";
        return "EN PROCESO";
    }

    public void asignarPaciente(Canil canil) {
        this.numeroCanilAsignado = canil.getNumeroCanil();
        canil.asignarPaciente(this);
    }
}
