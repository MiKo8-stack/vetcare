package vetcare.model;

public final class Propietario {
    private final String nombre;
    private final String dni;
    private final String telefono;
    
    public Propietario(String dni, String nombre, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getdni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }
    
    
}
