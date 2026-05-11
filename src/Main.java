import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

class Edge {
    char destino;
    int distancia;

    public Edge(char destino, int distancia) {
        this.destino = destino;
        this.distancia = distancia;
    }
}



class Graph {

    private Map<Character, List<Edge>> graph = new HashMap<>();

    public void addRoute(char origen, char destino, int distancia) {
        graph.putIfAbsent(origen, new ArrayList<>());
        graph.get(origen).add(new Edge(destino, distancia));
    }


    // Distancia de ruta

    public String calcularDistancia(String ruta) {
        int distancia = 0;

        for (int i = 0; i < ruta.length() - 1; i++) {
            char origen = ruta.charAt(i);
            char destino = ruta.charAt(i + 1);

            boolean encontrado = false;

            if (graph.containsKey(origen)) {
                for (Edge e : graph.get(origen)) {
                    if (e.destino == destino) {
                        distancia += e.distancia;
                        encontrado = true;
                        break;
                    }
                }
            }

            if (!encontrado) return "NO SUCH ROUTE";
        }

        return String.valueOf(distancia);
    }


    // Ejercicio 6

    public int contarRutasMaxStops(char inicio, char fin, int maxStops) {
        return dfsMaxStops(inicio, fin, 0, maxStops);
    }

    private int dfsMaxStops(char actual, char fin, int stops, int maxStops) {
        if (stops > maxStops) return 0;

        int count = 0;
        if (actual == fin && stops > 0) count++;

        if (!graph.containsKey(actual)) return count;

        for (Edge e : graph.get(actual)) {
            count += dfsMaxStops(e.destino, fin, stops + 1, maxStops);
        }

        return count;
    }

    // Ejercicio 7

    public int contarRutasExactStops(char inicio, char fin, int exactStops) {
        return dfsExactStops(inicio, fin, 0, exactStops);
    }

    private int dfsExactStops(char actual, char fin, int stops, int exactStops) {
        if (stops > exactStops) return 0;

        if (stops == exactStops) {
            return actual == fin ? 1 : 0;
        }

        int count = 0;

        if (!graph.containsKey(actual)) return 0;

        for (Edge e : graph.get(actual)) {
            count += dfsExactStops(e.destino, fin, stops + 1, exactStops);
        }

        return count;
    }


    // Ejercicio 8 - 9

    public int shortestPath(char inicio, char fin) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{inicio, 0});

        Map<Character, Integer> dist = new HashMap<>();

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            char nodo = (char) current[0];
            int distancia = current[1];

            if (dist.containsKey(nodo)) continue;
            dist.put(nodo, distancia);

            if (nodo == fin && distancia != 0) return distancia;

            if (!graph.containsKey(nodo)) continue;

            for (Edge e : graph.get(nodo)) {
                pq.add(new int[]{e.destino, distancia + e.distancia});
            }
        }

        return -1;
    }


    // Ejercicio 10

    public int contarRutasDistanciaMax(char inicio, char fin, int maxDist) {
        return dfsDistancia(inicio, fin, 0, maxDist);
    }

    private int dfsDistancia(char actual, char fin, int distancia, int maxDist) {
        if (distancia >= maxDist) return 0;

        int count = 0;

        if (actual == fin && distancia > 0) count++;

        if (!graph.containsKey(actual)) return count;

        for (Edge e : graph.get(actual)) {
            count += dfsDistancia(e.destino, fin, distancia + e.distancia, maxDist);
        }

        return count;
    }
}




public class Main extends JFrame {

    private JTextArea output;

    public Main() {
        setTitle("Trains Problem");
        setSize(1000, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton btn = new JButton("Ejecutar");
        output = new JTextArea();
        output.setEditable(false);

        JPanel panelSuperior = new JPanel();
        panelSuperior.add(btn);

        //add(btn, BorderLayout.NORTH);
        add(panelSuperior, BorderLayout.NORTH);
        //add(campo,  BorderLayout.CENTER);
        //add(campo2,  BorderLayout.CENTER);
        add(new JScrollPane(output), BorderLayout.CENTER);

        btn.addActionListener(e -> ejecutar());

        setVisible(true);
    }

    private void ejecutar() {
        Graph g = new Graph();

        String[] data = {
                "AB5","BC4","CD8","DC8","DE6",
                "AD5","CE2","EB3","AE7"
        };
        //String[] data = {}


        for (String s : data) {
            char o = s.charAt(0);
            char d = s.charAt(1);
            int dist = Integer.parseInt(s.substring(2));
            g.addRoute(o, d, dist);
        }

        output.setText("");

        output.append("Output #1: " + g.calcularDistancia("ABC") + "\n");
        output.append("Output #2: " + g.calcularDistancia("AD") + "\n");
        output.append("Output #3: " + g.calcularDistancia("ADC") + "\n");
        output.append("Output #4: " + g.calcularDistancia("AEBCD") + "\n");
        output.append("Output #5: " + g.calcularDistancia("AED") + "\n");

        output.append("Output #6: " + g.contarRutasMaxStops('C', 'C', 3) + "\n");
        output.append("Output #7: " + g.contarRutasExactStops('A', 'C', 4) + "\n");

        output.append("Output #8: " + g.shortestPath('A', 'C') + "\n");
        output.append("Output #9: " + g.shortestPath('B', 'B') + "\n");

        output.append("Output #10: " + g.contarRutasDistanciaMax('C', 'C', 30) + "\n");
    }

    public static void main(String[] args) {
        new Main();
    }
}