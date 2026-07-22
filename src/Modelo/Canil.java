package Modelo;

public class Canil {
    private int numeroCanil;
    private String tamano;
    private boolean disponible;
    private Paciente pacienteActual;

    public Canil(int numeroCanil, String tamano) {
        this.numeroCanil = numeroCanil;
        this.tamano = tamano;
        this.disponible = true;
        this.pacienteActual = null;
    }

    public int getNumeroCanil() { return numeroCanil; }
    public String getTamano() { return tamano; }
    public boolean isDisponible() { return disponible; }
    public Paciente getPacienteActual() { return pacienteActual; }

    public void asignarPaciente(Paciente p) {
        this.pacienteActual = p;
        this.disponible = false;
    }

    public void liberarCanil() {
        this.pacienteActual = null;
        this.disponible = true;
    }
}
