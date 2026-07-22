package Modelo;

import java.util.LinkedList;
import java.util.Queue;

public class Doctor extends Persona {
    private String nroColegiatura;
    private String especialidad;
    private String turno;
    private Queue<Paciente> colaPacientes;

    public Doctor(String dni, String nombre, String telefono, String correo,
                  String nroColegiatura, String especialidad, String turno) {
        super(dni, nombre, telefono, correo);
        this.nroColegiatura = nroColegiatura;
        this.especialidad = especialidad;
        this.turno = turno;
        this.colaPacientes = new LinkedList<>();
    }

    public void acolarPacientes(Paciente p) {
        colaPacientes.add(p);
    }

    public Paciente atenderSiguiente() {
        return colaPacientes.poll();
    }

    public int getTamanoCola() { return colaPacientes.size(); }
    public String getNroColegiatura() { return nroColegiatura; }
    public String getEspecialidad() { return especialidad; }
    public String getTurno() { return turno; }
    public Queue<Paciente> getColaPacientes() { return colaPacientes; }

    public void setNroColegiatura(String nroColegiatura) { this.nroColegiatura = nroColegiatura; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setTurno(String turno) { this.turno = turno; }
}
