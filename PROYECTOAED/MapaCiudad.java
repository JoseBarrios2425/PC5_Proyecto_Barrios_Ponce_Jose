/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROYECTOAED;
import java.util.ArrayList;
import uni.aed.tda.graphTDA.Graph;
import uni.aed.tda.graphTDA.Vertex;
import uni.aed.tda.graphTDA.Edge;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import uni.aed.tda.graphTDA.shortestpath.CostPathPair;
import uni.aed.tda.graphTDA.shortestpath.Dijkstra;
/**
 *
 * @author BRANDO
 */
public class MapaCiudad {
    private Graph<Lugar> grafo; 
    Map<Vertex<Lugar>, CostPathPair<Lugar>> distancias;
    
    //Constructor
    public MapaCiudad(){
        grafo = new Graph<Lugar>();
        cargarCiudad();
    }

    //getter
    public Graph<Lugar> getGrafo() {
        return grafo;
    }
    
    public void cargarCiudad() {

    List<Vertex<Lugar>> vertices = new ArrayList<>();  //Lista para guardar los vertices

    // --- HOSPITALES ---
    Vertex<Lugar> h1 = new Vertex<>(new Lugar("Hospital Central", TipoLugar.HOSPITAL, 100, 100));
    Vertex<Lugar> h2 = new Vertex<>(new Lugar("Hospital Norte", TipoLugar.HOSPITAL, 300, 80));
    Vertex<Lugar> h3 = new Vertex<>(new Lugar("Hospital Este", TipoLugar.HOSPITAL, 600, 120));
    Vertex<Lugar> h4 = new Vertex<>(new Lugar("Hospital Sur", TipoLugar.HOSPITAL, 150, 450));
    Vertex<Lugar> h5 = new Vertex<>(new Lugar("Clinica del Valle", TipoLugar.HOSPITAL, 500, 400));

    // --- BANCOS ---
    Vertex<Lugar> b1 = new Vertex<>(new Lugar("Banco Nacional", TipoLugar.BANCO, 150, 200));
    Vertex<Lugar> b2 = new Vertex<>(new Lugar("Banco del Sur", TipoLugar.BANCO, 320, 230));
    Vertex<Lugar> b3 = new Vertex<>(new Lugar("Banco Andino", TipoLugar.BANCO, 650, 260));
    Vertex<Lugar> b4 = new Vertex<>(new Lugar("Banco Centro", TipoLugar.BANCO, 400, 150));
    Vertex<Lugar> b5 = new Vertex<>(new Lugar("Banco Popular", TipoLugar.BANCO, 260, 380));

    // --- PARQUES ---
    Vertex<Lugar> p1 = new Vertex<>(new Lugar("Parque Central", TipoLugar.PARQUE, 220, 150));
    Vertex<Lugar> p2 = new Vertex<>(new Lugar("Parque Norte", TipoLugar.PARQUE, 350, 40));
    Vertex<Lugar> p3 = new Vertex<>(new Lugar("Parque del Lago", TipoLugar.PARQUE, 700, 180));
    Vertex<Lugar> p4 = new Vertex<>(new Lugar("Parque Bicentenario", TipoLugar.PARQUE, 80, 300));
    Vertex<Lugar> p5 = new Vertex<>(new Lugar("Parque del Sol", TipoLugar.PARQUE, 500, 300));

    // --- TIENDAS ---
    Vertex<Lugar> t1 = new Vertex<>(new Lugar("Tienda A", TipoLugar.TIENDA, 400, 300));
    Vertex<Lugar> t2 = new Vertex<>(new Lugar("Tienda B", TipoLugar.TIENDA, 600, 350));
    Vertex<Lugar> t3 = new Vertex<>(new Lugar("Tienda C", TipoLugar.TIENDA, 100, 400));
    Vertex<Lugar> t4 = new Vertex<>(new Lugar("Tienda D", TipoLugar.TIENDA, 720, 80));
    Vertex<Lugar> t5 = new Vertex<>(new Lugar("Tienda E", TipoLugar.TIENDA, 250, 500));

    // Agregar TODOS los vertices a la lista
    vertices.addAll(List.of(
        h1, h2, h3, h4, h5,
        b1, b2, b3, b4, b5,
        p1, p2, p3, p4, p5,
        t1, t2, t3, t4, t5
    ));

    // --- MUCHAS ARISTAS (Calles) ---
    List<Edge<Lugar>> calles = new ArrayList<>(); //Lista para las aristas

    // Hospital Central conexiones
    calles.add(new Edge<>(5, h1, b1));
    calles.add(new Edge<>(7, h1, p1));
    calles.add(new Edge<>(9, h1, h2));

    // Hospital Norte
    calles.add(new Edge<>(4, h2, p2));
    calles.add(new Edge<>(5, h2, b2));
    calles.add(new Edge<>(10, h2, h3));

    // Hospital Este
    calles.add(new Edge<>(8, h3, p3));
    calles.add(new Edge<>(6, h3, t2));
    calles.add(new Edge<>(9, h3, b3));

    // Hospital Sur
    calles.add(new Edge<>(7, h4, t3));
    calles.add(new Edge<>(6, h4, b5));
    calles.add(new Edge<>(8, h4, p4));

    // Clinica del Valle
    calles.add(new Edge<>(5, h5, p5));
    calles.add(new Edge<>(7, h5, t1));
    calles.add(new Edge<>(10, h5, t2));

    // Bancos
    calles.add(new Edge<>(4, b1, p1));
    calles.add(new Edge<>(6, b2, p1));
    calles.add(new Edge<>(9, b3, p3));
    calles.add(new Edge<>(7, b4, t1));
    calles.add(new Edge<>(8, b5, h4));

    // Parques entre sí
    calles.add(new Edge<>(10, p1, p2));
    calles.add(new Edge<>(6, p2, p3));
    calles.add(new Edge<>(8, p3, p5));
    calles.add(new Edge<>(9, p4, p1));
    calles.add(new Edge<>(5, p4, p5));

    // Tiendas
    calles.add(new Edge<>(8, t1, t2));
    calles.add(new Edge<>(10, t2, t4));
    calles.add(new Edge<>(6, t3, t1));
    calles.add(new Edge<>(7, t3, t5));

    // Extra conexiones para que la ciudad sea más compleja
    calles.add(new Edge<>(10, b4, h1));
    calles.add(new Edge<>(12, t4, h3));
    calles.add(new Edge<>(9, b3, p5));
    calles.add(new Edge<>(8, b2, t1));
    calles.add(new Edge<>(11, h5, b4));

    grafo = new Graph<>(vertices, calles); //Crea el grafo
}

   public Lugar buscarMasCercano(Lugar origen, TipoLugar tipo) {

    // 1. Buscar el vértice real dentro del grafo
    Vertex<Lugar> origenReal = buscarVertice(origen);
    if (origenReal == null) {
        System.out.println("Origen no existe en el grafo");
        return null;
    }

    // 2. Ejecutar Dijkstra
    Dijkstra dijkstra = new Dijkstra();
    distancias = dijkstra.getShortestPaths(grafo, origenReal);

    // 3. Buscar el mínimo
    int mejorCosto = Integer.MAX_VALUE;
    Lugar mejorLugar = null;

    for (Map.Entry<Vertex<Lugar>, CostPathPair<Lugar>> entrada : distancias.entrySet()) {
        Vertex<Lugar> v = entrada.getKey();
        CostPathPair<Lugar> cp = entrada.getValue();

        Lugar lugarActual = v.getValue();

        // Filtrar por tipo (Banco, Hospital, etc.)
        if (lugarActual.getTipo() != tipo) {
            continue;
        }

        // Obtener distancia calculada por Dijkstra
        int costo = cp.getCost();  // <-- tu CostPathPair tiene getCost()

        if (costo < mejorCosto) {
            mejorCosto = costo;
            mejorLugar = lugarActual;
        }
    }

    return mejorLugar;
}

    public Vertex<Lugar> buscarVertice(Lugar l) {
    for (Vertex<Lugar> v : grafo.getAllVertices()) {  //recorre cada vertice
        if (v.getValue().equals(l)) {
            return v;
        }
    }
    return null;
}

}
