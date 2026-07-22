package Controlador;

import Modelo.Canil;
import Modelo.Doctor;
import Modelo.Dueno;
import Modelo.Paciente;
import Modelo.Tratamiento;
import Modelo.ObservacionClinica;
import java.io.*;
import java.util.ArrayList;

public class SistemaData {
    public static ArrayList<Paciente> listaPacientes = new ArrayList<>();
    public static Canil[] pabellonCaniles = new Canil[10];
    public static ArrayList<Doctor> listaDoctores = new ArrayList<>();

    private static String projectDir = null;

    private static String getProjectDir() {
        if (projectDir != null) return projectDir;
        try {
            String codePath = SistemaData.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
            File codeDir = new File(codePath);
            projectDir = codeDir.getParentFile().getParentFile().getAbsolutePath();
        } catch (Exception e) {
            projectDir = System.getProperty("user.dir");
        }
        return projectDir;
    }

    private static File getFile(String filename) {
        File f = new File(getProjectDir(), filename);
        if (!f.exists()) {
            f = new File(filename);
        }
        return f;
    }

    public static final String[] ESPECIALIDADES = {
        "General", "Cirugia", "Dermatologia", "Cardiologia",
        "Oftalmologia", "Internista", "Emergencia", "Traumatologia"
    };

    public static final String[] TURNOS = {"Mañana", "Tarde", "Noche"};

    static {
        for (int i = 0; i < 10; i++) {
            String tamano = (i < 4) ? "Grande" : (i < 7) ? "Mediano" : "Pequeño";
            pabellonCaniles[i] = new Canil(i + 1, tamano);
        }
        cargarDoctores();
        if (listaDoctores.isEmpty()) {
            listaDoctores.add(new Doctor("00000001", "Dr. Juan Perez", "999888777", "jperez@patitas.com", "CMVP-4512", "General", "Mañana"));
            listaDoctores.add(new Doctor("00000002", "Dra. Maria Gomez", "955444333", "mgomez@patitas.com", "CMVP-7845", "Cirugia", "Tarde"));
            guardarDoctores();
        }
    }

    public static String getEspecialidadParaTratamiento(String nombreTratamiento) {
        String nombre = nombreTratamiento.toLowerCase();
        if (nombre.contains("cirugia") || nombre.contains("urgencia")) return "Cirugia";
        if (nombre.contains("hospitalizacion") || nombre.contains("infecciosos")) return "Internista";
        if (nombre.contains("monitoreo")) return "Cirugia";
        if (nombre.contains("traumatologia")) return "Traumatologia";
        if (nombre.contains("antiparasitario")) return "Dermatologia";
        return "General";
    }

    public static Doctor asignarDoctor(Paciente p) {
        String especialidad = getEspecialidadParaTratamiento(p.getTratamiento().getNombreTratamiento());
        p.setEspecialidadRequerida(especialidad);

        Doctor menosCargado = null;
        int menorCola = Integer.MAX_VALUE;

        for (Doctor doc : listaDoctores) {
            if (doc.getEspecialidad().equals(especialidad) && doc.getTamanoCola() < 5) {
                if (doc.getTamanoCola() < menorCola) {
                    menorCola = doc.getTamanoCola();
                    menosCargado = doc;
                }
            }
        }

        if (menosCargado == null) {
            for (Doctor doc : listaDoctores) {
                if (doc.getTamanoCola() < menorCola) {
                    menorCola = doc.getTamanoCola();
                    menosCargado = doc;
                }
            }
        }

        if (menosCargado != null) {
            menosCargado.acolarPacientes(p);
            p.setDoctorAsignado(menosCargado.getNombre());
        }
        return menosCargado;
    }

    public static boolean registrarDoctor(Doctor doctor) {
        for (Doctor d : listaDoctores) {
            if (d.getDni().equals(doctor.getDni())) {
                return false;
            }
        }
        listaDoctores.add(doctor);
        guardarDoctores();
        return true;
    }

    public static boolean actualizarDoctor(String dniOriginal, Doctor doctorActualizado) {
        for (int i = 0; i < listaDoctores.size(); i++) {
            Doctor d = listaDoctores.get(i);
            if (d.getDni().equals(dniOriginal)) {
                listaDoctores.set(i, doctorActualizado);
                guardarDoctores();
                return true;
            }
        }
        return false;
    }

    public static boolean eliminarDoctor(String dni) {
        for (int i = 0; i < listaDoctores.size(); i++) {
            if (listaDoctores.get(i).getDni().equals(dni)) {
                listaDoctores.remove(i);
                guardarDoctores();
                return true;
            }
        }
        return false;
    }

    public static Doctor buscarDoctorPorDni(String dni) {
        for (Doctor d : listaDoctores) {
            if (d.getDni().equals(dni)) {
                return d;
            }
        }
        return null;
    }

    public static void verificarTratamientos() {
        for (Paciente p : listaPacientes) {
            if (!p.isDadoDeAlta() && p.isTratamientoTerminado()) {
                System.out.println("Tratamiento terminado para: " + p.getNombreMascota());
            }
        }
    }

    public static ArrayList<Doctor> getDoctoresDisponibles() {
        ArrayList<Doctor> disponibles = new ArrayList<>();
        for (Doctor doc : listaDoctores) {
            if (doc.getTamanoCola() < 5) {
                disponibles.add(doc);
            }
        }
        return disponibles;
    }

    public static void guardarEnFichero() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getFile("pacientes.txt")))) {
            for (Paciente p : listaPacientes) {
                bw.write(p.getDueno().getDni() + "|" +
                         p.getDueno().getNombre() + "|" +
                         p.getDueno().getTelefono() + "|" +
                         p.getNombreMascota() + "|" +
                         p.getEspecie() + "|" +
                         p.getEdad() + "|" +
                         p.getTratamiento().getNombreTratamiento() + "|" +
                         p.getTratamiento().getTiempoEstimado() + "|" +
                         p.isDadoDeAlta() + "|" +
                         p.getNumeroCanilAsignado() + "|" +
                         p.getDoctorAsignado() + "|" +
                         p.getFechaInicio() + "|" +
                         p.getEspecialidadRequerida());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
        guardarObservaciones();
    }

    public static void guardarDoctores() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getFile("doctores.txt")))) {
            for (Doctor d : listaDoctores) {
                bw.write(d.getDni() + "|" +
                         d.getNombre() + "|" +
                         d.getTelefono() + "|" +
                         d.getCorreo() + "|" +
                         d.getNroColegiatura() + "|" +
                         d.getEspecialidad() + "|" +
                         d.getTurno());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar doctores: " + e.getMessage());
        }
    }

    public static void cargarDoctores() {
        File archivo = getFile("doctores.txt");
        if (!archivo.exists()) return;
        listaDoctores.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length < 7) continue;
                Doctor d = new Doctor(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6]);
                listaDoctores.add(d);
            }
        } catch (Exception e) {
            System.err.println("Error al cargar doctores: " + e.getMessage());
        }
    }

    public static void cargarDesdeFichero() {
        File archivo = getFile("pacientes.txt");
        if (!archivo.exists()) return;
        listaPacientes.clear();
        for (Canil c : pabellonCaniles) {
            c.liberarCanil();
        }
        for (Doctor doc : listaDoctores) {
            while (doc.atenderSiguiente() != null) {}
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length < 9) continue;

                String dni = datos[0];
                String nombreD = datos[1];
                String telf = datos[2];
                String nombreM = datos[3];
                String especie = datos[4];
                int edad = Integer.parseInt(datos[5]);
                String nombreT = datos[6];
                String tiempoT = datos[7];
                boolean alta = Boolean.parseBoolean(datos[8]);
                int numCanil = (datos.length >= 10) ? Integer.parseInt(datos[9]) : -1;
                String doctor = (datos.length >= 11) ? datos[10] : "";
                long fechaInicio = (datos.length >= 12) ? Long.parseLong(datos[11]) : System.currentTimeMillis();
                String especialidad = (datos.length >= 13) ? datos[12] : "";

                Dueno d = new Dueno(dni, nombreD, telf, "", "");
                Tratamiento t = new Tratamiento(nombreT, tiempoT);
                Paciente p = new Paciente(nombreM, especie, edad, d, t);
                p.setDadoDeAlta(alta);
                p.setNumeroCanilAsignado(numCanil);
                p.setDoctorAsignado(doctor);
                p.setFechaInicio(fechaInicio);
                p.setEspecialidadRequerida(especialidad);

                listaPacientes.add(p);

                if (!p.isDadoDeAlta() && numCanil >= 1 && numCanil <= 10) {
                    pabellonCaniles[numCanil - 1].asignarPaciente(p);
                }

                if (!doctor.isEmpty()) {
                    for (Doctor doc : listaDoctores) {
                        if (doc.getNombre().equals(doctor)) {
                            doc.acolarPacientes(p);
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar: " + e.getMessage());
        }
        cargarObservaciones();
    }

    public static void guardarObservaciones() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getFile("observaciones.txt")))) {
            for (Paciente p : listaPacientes) {
                for (ObservacionClinica obs : p.getObservaciones()) {
                    bw.write(p.getDueno().getDni() + "|" +
                             p.getNombreMascota() + "|" +
                             obs.getFechaHora() + "|" +
                             obs.getAutor() + "|" +
                             obs.getTemperatura() + "|" +
                             obs.getPeso() + "|" +
                             obs.getNotas());
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error al guardar observaciones: " + e.getMessage());
        }
    }

    public static void cargarObservaciones() {
        File archivo = getFile("observaciones.txt");
        if (!archivo.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split("\\|");
                if (datos.length < 7) continue;

                String dniDueno = datos[0];
                String nombreMascota = datos[1];
                long fechaHora = Long.parseLong(datos[2]);
                String autor = datos[3];
                double temperatura = Double.parseDouble(datos[4]);
                double peso = Double.parseDouble(datos[5]);
                String notas = datos[6];

                for (Paciente p : listaPacientes) {
                    if (p.getDueno().getDni().equals(dniDueno) &&
                        p.getNombreMascota().equals(nombreMascota)) {
                        ObservacionClinica obs = new ObservacionClinica(
                            fechaHora, autor, temperatura,
                            peso, notas
                        );
                        p.addObservacion(obs);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar observaciones: " + e.getMessage());
        }
    }
}
