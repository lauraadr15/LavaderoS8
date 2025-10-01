package lavadero;


import javax.swing.*;
import java.util.*;


public class MainApp {
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
TarifaService tarifa = new TarifaService();
RepositorioProduccion repo = new RepositorioProduccion();
MainController controller = new MainController(tarifa, repo);


List<Empleado> empleados = Arrays.asList(
new Empleado(1, "Juan", "Pérez"),
new Empleado(2, "Ana", "Gómez"),
new Empleado(3, "Luis", "Martínez")
);


MainView view = new MainView(controller, empleados);
view.setVisible(true);
});
}
}