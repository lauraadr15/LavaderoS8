package lavadero;


import java.time.*;
import java.util.*;


public class MainController {
private TarifaService tarifaService;
private RepositorioProduccion repo;
private int idCounter = 1;


public MainController(TarifaService tarifaService, RepositorioProduccion repo) {
this.tarifaService = tarifaService;
this.repo = repo;
}


public void registrarServicio(LocalDate fecha, LocalTime hora, TipoServicio ts, Vehiculo v, Empleado e) {
double costo = tarifaService.getTarifa(ts, v.getTipo());
RegistroServicio reg = new RegistroServicio(idCounter++, fecha, hora, ts, v, e, costo);
repo.agregar(reg);
}


public List<RegistroServicio> obtenerTodos() { return repo.listar(); }
public List<RegistroServicio> obtenerPorServicio(TipoServicio ts) { return repo.buscarPorServicio(ts); }
public List<RegistroServicio> obtenerPorEmpleado(Empleado e) { return repo.buscarPorEmpleado(e.getId()); }
public List<RegistroServicio> obtenerPorRango(LocalDate inicio, LocalDate fin) { return repo.buscarPorRango(inicio, fin); }
}