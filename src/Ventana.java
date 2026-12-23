
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ventana extends JFrame {

    private JPanel panel1;
    private JTabbedPane tabbedPane1;

    private JLabel lblTitulo;
    private JLabel lblVertices;
    private JTextField txtVertices;
    private JLabel lblAristas;
    private JTextArea txtAristas;

    private JButton btnIrColorear;

    private JLabel lblInstruccion;
    private JPanel panelDibujo;
    private JButton btnColorear;
    private JButton btnLimpiar;

    private JLabel lblResultadoTitulo;
    private JTextArea txtResultado;
    private JLabel lblVerResultados;
    private JButton btnVerResultados;
    private JButton btnNuevoGrafo;
    private JTextArea txtAsignacion;
    private JLabel lblEstado;
    private JLabel lblCantidadColores;

    private Grafo grafo;

    public Ventana() {

        setContentPane(panel1);

        setTitle("Coloreado de Grafos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        txtResultado.setEditable(false);
        txtAsignacion.setEditable(false);

        panelDibujo.setLayout(new BorderLayout());
        panelDibujo.setBackground(Color.WHITE);

        btnIrColorear.addActionListener(e -> irAColorear());
        btnColorear.addActionListener(e -> colorearGrafo());
        btnLimpiar.addActionListener(e -> limpiar());

        btnVerResultados.addActionListener(e -> verResultados());
        btnNuevoGrafo.addActionListener(e -> limpiar());

        lblCantidadColores.setText("Cantidad mínima de colores: pendiente");
        lblEstado.setText("Estado: pendiente");
    }

    private void irAColorear() {

        if (txtVertices.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Primero debes ingresar los vértices.");
            return;
        }

        if (txtAristas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Primero debes ingresar las aristas.");
            return;
        }

        tabbedPane1.setSelectedIndex(1);
    }

    private void colorearGrafo() {

        try {

            String textoVertices = txtVertices.getText().trim();

            if (textoVertices.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Ingresa los vértices.");
                return;
            }

            String[] lista = textoVertices.split(",");
            ArrayList<String> vertices = new ArrayList<>();

            for (String v : lista) {

                String vertice = v.trim();

                if (vertice.isEmpty() || vertices.contains(vertice)) {
                    JOptionPane.showMessageDialog(this,
                            "Hay vértices vacíos o repetidos.");
                    return;
                }

                vertices.add(vertice);
            }

            grafo = new Grafo(vertices);

            String textoAristas = txtAristas.getText().trim();

            if (!textoAristas.isEmpty()) {

                String[] lineas = textoAristas.split("\\R");

                for (String linea : lineas) {

                    String[] partes = linea.trim().split("-");

                    if (partes.length != 2) {
                        JOptionPane.showMessageDialog(this,
                                "Formato incorrecto. Usa A-B.");
                        grafo = null;
                        return;
                    }

                    String a = partes[0].trim();
                    String b = partes[1].trim();

                    if (!grafo.agregarConexion(a, b)) {
                        JOptionPane.showMessageDialog(this,
                                "Conexión inválida: " + linea);
                        grafo = null;
                        return;
                    }
                }
            }

            boolean resultado = grafo.colorear();

            if (!resultado) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo colorear el grafo.");
                grafo = null;
                return;
            }

            mostrarResultados();

            panelDibujo.removeAll();

            LienzoGrafo lienzo = new LienzoGrafo(
                    grafo.getVertices(),
                    grafo.getConexiones(),
                    grafo.getColores()
            );

            panelDibujo.add(lienzo, BorderLayout.CENTER);

            panelDibujo.revalidate();
            panelDibujo.repaint();

            tabbedPane1.setSelectedIndex(1);

            JOptionPane.showMessageDialog(this,
                    "¡El grafo se coloreó correctamente!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Revisa los datos ingresados.");
        }
    }

    private void mostrarResultados() {

        if (grafo == null) {
            return;
        }

        int cantidad = grafo.getCantidadColores();

        lblCantidadColores.setText(
                "Cantidad mínima de colores: " + cantidad);

        lblEstado.setText("Estado: coloreado válido");

        String[] nombresColores = {
                "Rojo", "Azul", "Verde", "Amarillo",
                "Naranja", "Morado", "Celeste",
                "Rosa", "Gris", "Café"
        };

        StringBuilder asignacion = new StringBuilder();

        asignacion.append("ASIGNACIÓN DE COLORES\n");
        asignacion.append("============================\n\n");

        StringBuilder resumen = new StringBuilder();

        resumen.append("RESUMEN DEL GRAFO\n\n");

        resumen.append("Total de vértices: ");
        resumen.append(grafo.getVertices().size());
        resumen.append("\n");

        int totalAristas = 0;

        for (String vertice : grafo.getVertices()) {
            totalAristas += grafo.getConexiones().get(vertice).size();
        }

        totalAristas = totalAristas / 2;

        resumen.append("Total de aristas: ");
        resumen.append(totalAristas);
        resumen.append("\n");

        resumen.append("Cantidad de colores utilizados: ");
        resumen.append(cantidad);
        resumen.append("\n\n");

        resumen.append("COMPROBACIÓN\n");
        resumen.append("============================\n");
        resumen.append("Coloreado válido.\n");
        resumen.append("Los vértices conectados tienen colores diferentes.\n");
        resumen.append("Se encontró una coloración con el mínimo número de colores.\n");

        for (String vertice : grafo.getVertices()) {

            int numeroColor = grafo.getColores().get(vertice);

            String nombreColor;

            if (numeroColor < nombresColores.length) {
                nombreColor = nombresColores[numeroColor];
            } else {
                nombreColor = "Color " + (numeroColor + 1);
            }

            asignacion.append("Vértice ");
            asignacion.append(vertice);
            asignacion.append(": ");
            asignacion.append(nombreColor);
            asignacion.append("\n");
        }

        txtAsignacion.setText(asignacion.toString());
        txtResultado.setText(resumen.toString());
    }

    private void verResultados() {

        if (grafo == null || grafo.getColores().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Primero debes colorear correctamente el grafo.");

            return;
        }

        mostrarResultados();
        tabbedPane1.setSelectedIndex(2);
    }

    private void limpiar() {

        txtVertices.setText("");
        txtAristas.setText("");
        txtResultado.setText("");
        txtAsignacion.setText("");

        lblCantidadColores.setText(
                "Cantidad mínima de colores: pendiente");

        lblEstado.setText("Estado: pendiente");

        panelDibujo.removeAll();
        panelDibujo.revalidate();
        panelDibujo.repaint();

        grafo = null;

        tabbedPane1.setSelectedIndex(0);
    }
}
