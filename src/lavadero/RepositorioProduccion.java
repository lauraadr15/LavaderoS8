package lavadero;


import java.time.*;
import java.util.*;


public class RepositorioProduccion {
private List<RegistroServicio> registros;


public RepositorioProduccion() {
registros = new ArrayList<>();
}


public void agregar(RegistroServicio reg) {
registros.add(reg);
}


public List<RegistroServicio> listar() { return registros; }


public List<RegistroServicio> buscarPorEmpleado(int idEmpleado) {
List<RegistroServicio> result = new ArrayList<>();
for (RegistroServicio r : registros) {
if (r.getEmpleado().getId() == idEmpleado) {
result.add(r);
}
}
return result;
}


public List<RegistroServicio> buscarPorServicio(TipoServicio tipo) {
List<RegistroServicio> result = new ArrayList<>();
for (RegistroServicio r : registros) {
if (r.getServicio() == tipo) {
result.add(r);
}
}
return result;
}


public List<RegistroServicio> buscarPorRango(LocalDate inicio, LocalDate fin) {
List<RegistroServicio> result = new ArrayList<>();
for (RegistroServicio r : registros) {
if (!r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin)) {
result.add(r);
}
}
return result;
}
}