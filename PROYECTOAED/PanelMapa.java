package PROYECTOAED;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import uni.aed.tda.graphTDA.Edge;
import uni.aed.tda.graphTDA.Vertex;
import uni.aed.tda.graphTDA.shortestpath.CostPathPair;

public class PanelMapa extends JPanel {
    private MapaCiudad mapa;
    private Lugar origen;
    private Lugar destino;

    //Constructor
    public PanelMapa(MapaCiudad mapa, Lugar origen, Lugar destino) {
        this.mapa = mapa;
        this.origen = origen;
        this.destino = destino;
        setPreferredSize(new Dimension(800, 600));  //Dimensiones de la ventana
    }

    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);  //limpia el panel (pinta fondo) y evita problemas de dibujo sobre residuos previos

        // --- Dibujar aristas ---
        g.setColor(Color.GRAY);  //Color gris por defeccto
        for (Edge<Lugar> arista : mapa.getGrafo().getAllEdges()) {  //recorre todos los verrtices

            Lugar a = arista.getFromVertex().getValue();  //obtiene vertice de origen
            Lugar b = arista.getToVertex().getValue();   //Obtiene vertice de llegada

            //Coordenadas para dibujar las lineas
            int x1 = a.getX();
            int y1 = a.getY();
            int x2 = b.getX();
            int y2 = b.getY();

            // Ver si la arista está en el camino más corto
            boolean enCamino = false;
            if (mapa.distancias != null && destino != null && origen != null) {
                Vertex<Lugar> vertDestino = mapa.buscarVertice(destino);
                CostPathPair<Lugar> cp = mapa.distancias.get(vertDestino);
                if (cp != null) {
                    for (Edge<Lugar> e : cp.getPath()) {
                        if ((e.getFromVertex().getValue().equals(a) && e.getToVertex().getValue().equals(b)) ||
                            (e.getFromVertex().getValue().equals(b) && e.getToVertex().getValue().equals(a))) {
                            enCamino = true;
                            break;
                        }
                    }
                }
            }
            //Dibuja la arista de rojo si esta en el camini
            if (enCamino) {
                g.setColor(Color.RED);
                g.drawLine(x1, y1, x2, y2);
                g.setColor(Color.GRAY); // restaurar color
            } else {
                g.drawLine(x1, y1, x2, y2); //si no esta en el camino dibuja en gris
            }

            // Dibujar peso
            String peso = String.valueOf(arista.getCost());
            //Punto medio
            int xm = (x1 + x2) / 2;
            int ym = (y1 + y2) / 2;
            g.setColor(Color.BLUE);
            g.drawString(peso, xm, ym); //dibuja en azul
            g.setColor(Color.GRAY);  //Restaura el color
        }

        // --- Dibujar lugares ---
        for (Vertex<Lugar> v : mapa.getGrafo().getAllVertices()) {
            Lugar lugar = v.getValue();
            int x = lugar.getX();
            int y = lugar.getY();

            g.setColor(Color.BLUE);
            g.fillOval(x - 5, y - 5, 10, 10);  //dibuja un punto relleno centrado en x,y

            g.setColor(Color.BLACK);
            g.drawString(lugar.getNombre(), x + 5, y - 5);
        }
    }
}
