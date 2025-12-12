package PROYECTOAED;

import javax.swing.*;
import java.awt.*;

public class VentanaResultado extends JFrame {

    public VentanaResultado(MapaCiudad mapa, Lugar origen, TipoLugar tipo, Lugar destino) {
        setTitle("Resultado de la búsqueda");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Texto
        JTextArea area = new JTextArea();
        area.setEditable(false);
        if (destino == null) {
            area.setText("No existe un lugar de tipo " + tipo + " en el mapa.");
        } else {
            area.setText(
                "Origen: " + origen.getNombre() + "\n" +
                "Tipo buscado: " + tipo + "\n\n" +
                "Lugar más cercano encontrado:\n" +
                destino.getNombre() + "\n" +
                "Posición: (" + destino.getX() + ", " + destino.getY() + ")\n"
            );
        }
        add(new JScrollPane(area), BorderLayout.NORTH);

        // Panel del mapa con camino resaltado
        PanelMapa panel = new PanelMapa(mapa, origen, destino);
        add(panel, BorderLayout.CENTER);
    }
}
