import java.util.Objects;

public class TAlumno implements Comparable<TAlumno> {
    private final String cedula;   // 4 dígitos
    private final String nombre;
    private final String apellido;

    public TAlumno(String cedula, String nombre, String apellido) {
        this.cedula   = cedula;
        this.nombre   = nombre;
        this.apellido = apellido;
    }

    public String getCedula()   { return cedula; }
    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }

    // Para que la intersección/unión funcione correctamente
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TAlumno)) return false;
        return cedula.equals(((TAlumno) o).cedula);
    }

    @Override
    public int hashCode() { return Objects.hash(cedula); }

    // Orden natural por cédula (necesario para las listas ordenadas)
    @Override
    public int compareTo(TAlumno otro) {
        return this.cedula.compareTo(otro.cedula);
    }

    @Override
    public String toString() {
        return "[" + cedula + "] " + nombre + " " + apellido;
    }
}