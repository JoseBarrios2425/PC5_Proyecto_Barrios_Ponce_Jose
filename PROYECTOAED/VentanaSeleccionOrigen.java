package PROYECTOAED;

import javax.swing.*;
import java.awt.*;
import uni.aed.tda.graphTDA.Vertex;

public class VentanaSeleccionOrigen extends JFrame {

    private JComboBox<Lugar> comboOrigen;
    private JButton btnSiguiente;

    public VentanaSeleccionOrigen(MapaCiudad mapa) {
        setTitle("Selecciona tu posición actual"); // título breve
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Pregunta
        JLabel pregunta = new JLabel("¿Dónde te encuentras actualmente?");
        pregunta.setAlignmentX(Component.CENTER_ALIGNMENT);
        pregunta.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(pregunta);

        panel.add(Box.createRigidArea(new Dimension(0, 15))); // espacio vertical

        // ComboBox con lugares
        comboOrigen = new JComboBox<>();
        for (Vertex<Lugar> v : mapa.getGrafo().getAllVertices()) {
            comboOrigen.addItem(v.getValue());
        }
        comboOrigen.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(comboOrigen);

        panel.add(Box.createRigidArea(new Dimension(0, 15))); // espacio vertical

        // Botón
        btnSiguiente = new JButton("Continuar");
        btnSiguiente.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnSiguiente);

        btnSiguiente.addActionListener(e -> {
            Lugar origen = (Lugar) comboOrigen.getSelectedItem();
            new VentanaSeleccionTipo(mapa, origen).setVisible(true);
            dispose();
        });

        add(panel); // agregar panel a la ventana
    }
}
