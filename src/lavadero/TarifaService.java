package lavadero;


import java.util.*;


public class TarifaService {
private Map<TipoServicio, Map<TipoVehiculo, Double>> tarifas;


public TarifaService() {
tarifas = new HashMap<>();
setTarifa(TipoServicio.LAVADO_BASICO, TipoVehiculo.AUTOMOVIL, 25000.0);
setTarifa(TipoServicio.LAVADO_BASICO, TipoVehiculo.CAMIONETA, 35000.0);
setTarifa(TipoServicio.LAVADO_ESPECIAL, TipoVehiculo.AUTOMOVIL, 40000.0);
setTarifa(TipoServicio.LAVADO_ESPECIAL, TipoVehiculo.CAMIONETA, 50000.0);
}


public void setTarifa(TipoServicio ts, TipoVehiculo tv, double precio) {
tarifas.computeIfAbsent(ts, k -> new HashMap<>()).put(tv, precio);
}


public double getTarifa(TipoServicio ts, TipoVehiculo tv) {
return tarifas.getOrDefault(ts, new HashMap<>()).getOrDefault(tv, 0.0);
}
}