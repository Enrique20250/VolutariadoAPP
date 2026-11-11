package com.udh.pomostudy.model;

import java.util.ArrayList;
public class DatosApp {
    public static ArrayList<Asignatura> asignaturas = new ArrayList<>();
    public static ArrayList<Objetivo> objetivos = new ArrayList<>();
    public static ArrayList<SesionPomodoro> sesiones = new ArrayList<>();
    static {
        asignaturas.add(new Asignatura(0, "Aplicaciones Móviles", "Asignatura", "Alta", true));
        asignaturas.add(new Asignatura(1, "Base de Datos", "Asignatura", "Media", false));
        asignaturas.add(new Asignatura(2, "Proyecto de Tesis", "Proyecto", "Alta", true));

        Objetivo o0 = new Objetivo(0, asignaturas.get(0), "Terminar el Hito 2", 300);
        Objetivo o1 = new Objetivo(1, asignaturas.get(1), "Repasar consultas SQL", 240);
        Objetivo o2 = new Objetivo(2, asignaturas.get(2), "Redactar el marco teórico", 600);
        o0.sumarMinutos(120);
        o1.sumarMinutos(200);
        o2.sumarMinutos(90);
        objetivos.add(o0);
        objetivos.add(o1);
        objetivos.add(o2);
        sesiones.add(new SesionPomodoro(0, o0, "Diseñar el modelo de datos", 2, 25, 5, true));
    }
    public static Asignatura getAsignaturaPorId(int id) {
        for (Asignatura a : asignaturas) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }
    public static SesionPomodoro getSesionPorId(int id) {
        for (SesionPomodoro s : sesiones) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
    public static int contarObjetivos(Asignatura asignatura) {
        int cantidad = 0;
        for (Objetivo o : objetivos) {
            if (o.getAsignatura() == asignatura) {
                cantidad++;
            }
        }
        return cantidad;
    }
}