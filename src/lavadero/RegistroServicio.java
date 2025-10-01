package lavadero;


import java.time.*;


public class RegistroServicio {
private int id;
private LocalDate fecha;
private LocalTime hora;
private TipoServicio servicio;
private Vehiculo vehiculo;
private Empleado empleado;
private double costo;


public RegistroServicio(int id, LocalDate fecha, LocalTime hora, TipoServicio servicio,
Vehiculo vehiculo, Empleado empleado, double costo) {
this.id = id;
this.fecha = fecha;
this.hora = hora;
this.servicio = servicio;
this.vehiculo = vehiculo;
this.empleado = empleado;
this.costo = costo;
}


public int getId() { return id; }
public LocalDate getFecha() { return fecha; }
public LocalTime getHora() { return hora; }
public TipoServicio getServicio() { return servicio; }
public Vehiculo getVehiculo() { return vehiculo; }
public Empleado getEmpleado() { return empleado; }
public double getCosto() { return costo; }


@Override
public String toString() {
return id + " | " + fecha + " " + hora + " | " + servicio + " | " +
vehiculo.getPlaca() + " | " + empleado.getNombreCompleto() + " | $" + costo;
}
}