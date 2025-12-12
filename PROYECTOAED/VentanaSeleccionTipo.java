package PROYECTOAED;

import javax.swing.*;
import java.awt.*;

public class VentanaSeleccionTipo extends JFrame {

    private JComboBox<TipoLugar> comboTipo;
    private JButton btnBuscar;

    public VentanaSeleccionTipo(MapaCiudad mapa, Lugar origen) {
        setTitle("Selecciona el tipo de lugar"); // título más breve
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // organiza verticalmente
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // margen

        // Pregunta como JLabel
        JLabel pregunta = new JLabel("¿A qué tipo de lugar quieres ir?");
        pregunta.setAlignmentX(Component.CENTER_ALIGNMENT);
        pregunta.setFont(new Font("Arial", Font.BOLD, 16)); // más visible
        panel.add(pregunta);

        panel.add(Box.createRigidArea(new Dimension(0, 15))); // espacio vertical

        // ComboBox
        comboTipo = new JComboBox<>(TipoLugar.values());
        comboTipo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(comboTipo);

        panel.add(Box.createRigidArea(new Dimension(0, 15))); // espacio vertical

        // Botón
        btnBuscar = new JButton("Buscar más cercano");
        btnBuscar.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnBuscar);

        btnBuscar.addActionListener(e -> {
            TipoLugar tipo = (TipoLugar) comboTipo.getSelectedItem();
            Lugar destino = mapa.buscarMasCercano(origen, tipo);
            new VentanaResultado(mapa, origen, tipo, destino).setVisible(true);
            dispose();
        });

        add(panel); // agregar panel a la ventana
    }
}
