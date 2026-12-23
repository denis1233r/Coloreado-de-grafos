import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Grafo {

    private ArrayList<String> vertices;
    private HashMap<String, ArrayList<String>> conexiones;
    private HashMap<String, Integer> colores;

    public Grafo(ArrayList<String> vertices) {
        this.vertices = vertices;
        conexiones = new HashMap<>();
        colores = new HashMap<>();

        for (String vertice : vertices) {
            conexiones.put(vertice, new ArrayList<>());
        }
    }

    public boolean agregarConexion(String a, String b) {
        if (!conexiones.containsKey(a) || !conexiones.containsKey(b)) {
            return false;
        }

        if (a.equals(b)) {
            return false;
        }

        if (conexiones.get(a).contains(b)) {
            return false;
        }

        conexiones.get(a).add(b);
        conexiones.get(b).add(a);

        return true;
    }

    private boolean esValido(String vertice, int color) {
        for (String vecino : conexiones.get(vertice)) {
            if (colores.containsKey(vecino) &&
                    colores.get(vecino) == color) {
                return false;
            }
        }

        return true;
    }

    private boolean resolver(int posicion, int cantidadColores) {
        if (posicion == vertices.size()) {
            return true;
        }

        String vertice = vertices.get(posicion);

        for (int color = 0; color < cantidadColores; color++) {
            if (esValido(vertice, color)) {
                colores.put(vertice, color);

                if (resolver(posicion + 1, cantidadColores)) {
                    return true;
                }

                colores.remove(vertice);
            }
        }

        return false;
    }

    public boolean colorear() {
        for (int cantidad = 1; cantidad <= vertices.size(); cantidad++) {
            colores.clear();

            if (resolver(0, cantidad)) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<String> getVertices() {
        return vertices;
    }

    public HashMap<String, ArrayList<String>> getConexiones() {
        return conexiones;
    }

    public HashMap<String, Integer> getColores() {
        return colores;
    }

    public int getCantidadColores() {
        HashSet<Integer> usados = new HashSet<>(colores.values());
        return usados.size();
    }
}