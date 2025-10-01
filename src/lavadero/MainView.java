package lavadero;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class MainView extends JFrame {
    private MainController controller;
    private JTextArea outputArea;
    private JComboBox<TipoServicio> servicioBox;
    private JComboBox<TipoVehiculo> vehiculoBox;
    private JTextField placaField;
    private JComboBox<Empleado> empleadoBox;

    public MainView(MainController controller, List<Empleado> empleados) {
        this.controller = controller;
        setTitle("Centro de Lavado La Estrella");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel de registro
        JPanel formPanel = new JPanel(new GridLayout(5, 2));
        servicioBox = new JComboBox<>(TipoServicio.values());
        vehiculoBox = new JComboBox<>(TipoVehiculo.values());
        placaField = new JTextField();
        empleadoBox = new JComboBox<>(empleados.toArray(new Empleado[0]));

        formPanel.add(new JLabel("Servicio:"));
        formPanel.add(servicioBox);
        formPanel.add(new JLabel("Vehículo:"));
        formPanel.add(vehiculoBox);
        formPanel.add(new JLabel("Placa:"));
        formPanel.add(placaField);
        formPanel.add(new JLabel("Empleado:"));
        formPanel.add(empleadoBox);

        JButton registrarBtn = new JButton("Registrar");
        registrarBtn.addActionListener(e -> {
            TipoServicio ts = (TipoServicio) servicioBox.getSelectedItem();
            TipoVehiculo tv = (TipoVehiculo) vehiculoBox.getSelectedItem();
            String placa = placaField.getText();
            Empleado emp = (Empleado) empleadoBox.getSelectedItem();
            Vehiculo v = new Vehiculo(placa, tv);
            controller.registrarServicio(LocalDate.now(), java.time.LocalTime.now(), ts, v, emp);
            mostrarDatos(controller.obtenerTodos());
        });

        formPanel.add(registrarBtn);
        add(formPanel, BorderLayout.NORTH);

        // Área de resultados
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Panel de botones de reportes
        JPanel reportPanel = new JPanel();

        JButton btnPorServicio = new JButton("Reporte por Servicio");
        btnPorServicio.addActionListener(e -> {
            TipoServicio ts = (TipoServicio) JOptionPane.showInputDialog(
                    this,
                    "Seleccione servicio",
                    "Reporte",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    TipoServicio.values(),
                    TipoServicio.LAVADO_BASICO
            );
            if (ts != null) mostrarDatos(controller.obtenerPorServicio(ts));
        });

        JButton btnPorEmpleado = new JButton("Reporte por Empleado");
        btnPorEmpleado.addActionListener(e -> {
            Object selected = JOptionPane.showInputDialog(
                    this,
                    "Seleccione empleado",
                    "Reporte",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    empleados.toArray(),
                    empleados.get(0)
            );
            if (selected instanceof Empleado emp) {
                mostrarDatos(controller.obtenerPorEmpleado(emp));
            }
        });

        JButton btnPorRango = new JButton("Reporte por Fechas");
        btnPorRango.addActionListener(e -> {
            String inicioStr = JOptionPane.showInputDialog(this, "Fecha inicio (YYYY-MM-DD):");
            String finStr = JOptionPane.showInputDialog(this, "Fecha fin (YYYY-MM-DD):");
            try {
                LocalDate inicio = LocalDate.parse(inicioStr);
                LocalDate fin = LocalDate.parse(finStr);
                mostrarDatos(controller.obtenerPorRango(inicio, fin));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Fechas inválidas");
            }
        });

        reportPanel.add(btnPorServicio);
        reportPanel.add(btnPorEmpleado);
        reportPanel.add(btnPorRango);

        add(reportPanel, BorderLayout.SOUTH);
    }

    private void mostrarDatos(List<RegistroServicio> registros) {
        outputArea.setText("");
        for (RegistroServicio r : registros) {
            outputArea.append(r.toString() + "\n");
        }
    }
}
