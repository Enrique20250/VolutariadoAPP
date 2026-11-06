package com.udh.pomostudy.model;
import java.util.ArrayList;
import java.util.List;
public class DatosEjemplo {
    private static final List<Asignatura> LISTA = new ArrayList<>();
    static {
        LISTA.add(new Asignatura(0, "Aplicaciones Móviles", "Asignatura", "Alta",
                "Presentar el Hito 1 del proyecto", 300, 120));
        LISTA.add(new Asignatura(1, "Base de Datos", "Asignatura", "Alta",
                "Repasar normalización y consultas SQL", 240, 200));
        LISTA.add(new Asignatura(2, "Ingeniería de Software", "Asignatura", "Media",
                "Terminar los diagramas UML", 180, 45));
        LISTA.add(new Asignatura(3, "Redes de Computadoras", "Asignatura", "Baja",
                "Estudiar el modelo TCP/IP", 150, 150));
        LISTA.add(new Asignatura(4, "Proyecto de Tesis", "Proyecto", "Alta",
                "Redactar el marco teórico", 600, 90));
        LISTA.add(new Asignatura(5, "Inglés Técnico", "Asignatura", "Media",
                "Practicar vocabulario de programación", 120, 30));
    }
    public static List<Asignatura> getAsignaturas() {
        return LISTA;
    }
    public static Asignatura getPorId(int id) {
        for (Asignatura a : LISTA) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }
}
