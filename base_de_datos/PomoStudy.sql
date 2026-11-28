CREATE TABLE asignaturas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    tipo TEXT,
    prioridad TEXT,
    recordatorio INTEGER,
    minutos_acumulados INTEGER DEFAULT 0
);

CREATE TABLE objetivos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_asignatura INTEGER NOT NULL,
    descripcion TEXT NOT NULL,
    meta_minutos INTEGER NOT NULL,
    minutos_dedicados INTEGER DEFAULT 0,
    FOREIGN KEY (id_asignatura) REFERENCES asignaturas(id)
);

CREATE TABLE sesiones (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_objetivo INTEGER NOT NULL,
    tema TEXT NOT NULL,
    pomodoros INTEGER NOT NULL,
    trabajo_min INTEGER NOT NULL,
    descanso_min INTEGER NOT NULL,
    sonido INTEGER,
    finalizada INTEGER DEFAULT 0,
    completa INTEGER DEFAULT 0,
    minutos_reales INTEGER DEFAULT 0,
    fecha TEXT DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_objetivo) REFERENCES objetivos(id)
);

INSERT INTO asignaturas
(nombre, tipo, prioridad, recordatorio, minutos_acumulados)
VALUES
('Aplicaciones Moviles', 'Curso', 'Alta', 1, 0),
('Base de Datos', 'Curso', 'Media', 1, 0),
('Proyecto de Tesis', 'Proyecto', 'Alta', 0, 0);

INSERT INTO objetivos
(id_asignatura, descripcion, meta_minutos, minutos_dedicados)
VALUES
(1, 'Desarrollar funcionalidades de PomoStudy', 300, 0),
(2, 'Repasar SQLite', 180, 0),
(3, 'Avanzar el proyecto de tesis', 240, 0);

INSERT INTO sesiones
(id_objetivo, tema, pomodoros, trabajo_min, descanso_min,
 sonido, finalizada, completa, minutos_reales)
VALUES
(1, 'CRUD de sesiones', 2, 25, 5, 1, 0, 0, 0),
(2, 'Consultas SQLite', 2, 25, 5, 1, 0, 0, 0),
(3, 'Avance de tesis', 3, 25, 5, 0, 0, 0, 0);