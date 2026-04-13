import java.util.Comparator;

import ucu.edu.aed.tda.TDAConjunto;

public class Main {

    public static void main(String[] args) {

        // ── 1. Crear cursos ────────────────────────────────────────────────────
        Comparator<TAlumno> porCedula = Comparator.comparing(TAlumno::getCedula);
        Conjunto<TAlumno> aed1 = new Conjunto<>(porCedula);
        Conjunto<TAlumno> pf   = new Conjunto<>(porCedula);

        // ── 2. Crear alumnos ───────────────────────────────────────────────────
        TAlumno a1 = new TAlumno("1001", "Ana",     "García");
        TAlumno a2 = new TAlumno("1002", "Bruno",   "López");
        TAlumno a3 = new TAlumno("1003", "Carla",   "Martínez");
        TAlumno a4 = new TAlumno("1004", "Diego",   "Pérez");
        TAlumno a5 = new TAlumno("1005", "Elena",   "Rodríguez");
        TAlumno a6 = new TAlumno("1006", "Fabián",  "Sosa");

        // ── 3. Asignar alumnos ─────────────────────────────────────────────────
        // AED1: a1, a2, a3, a4
        aed1.agregar(a1);
        aed1.agregar(a2);
        aed1.agregar(a3);
        aed1.agregar(a4);

        // PF: a3, a4, a5, a6  (a3 y a4 están en ambos)
        pf.agregar(a3);
        pf.agregar(a4);
        pf.agregar(a5);
        pf.agregar(a6);

        // ── 4. Unión ───────────────────────────────────────────────────────────
        System.out.println("=== Alumnos en AED1 o PF (unión) ===");
        TDAConjunto<TAlumno> u = aed1.union(pf);
        for (int i = 0; i < u.tamaño(); i++) {
            System.out.println("  " + u.obtener(i));
        }

        // ── 5. Intersección ────────────────────────────────────────────────────
        System.out.println("\n=== Alumnos en AED1 y PF simultáneamente (intersección) ===");
        TDAConjunto<TAlumno> inter = aed1.interseccion(pf);
        for (int i = 0; i < inter.tamaño(); i++) {
            System.out.println("  " + inter.obtener(i));
        }
    }
}