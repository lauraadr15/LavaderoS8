package lavadero;

public class Empleado {
private int id;
private String nombre;
private String apellido;


public Empleado(int id, String nombre, String apellido) {
this.id = id;
this.nombre = nombre;
this.apellido = apellido;
}


public int getId() { return id; }
public String getNombreCompleto() { return nombre + " " + apellido; }


@Override
public String toString() {
return getNombreCompleto();
}
}