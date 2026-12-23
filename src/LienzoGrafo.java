import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.HashMap;

public class LienzoGrafo extends JPanel {

    private ArrayList<String> vertices;
    private HashMap<String, ArrayList<String>> conexiones;
    private HashMap<String, Integer> colores;

    public LienzoGrafo(
            ArrayList<String> vertices,
            HashMap<String, ArrayList<String>> conexiones,
            HashMap<String, Integer> colores) {

        this.vertices = vertices;
        this.conexiones = conexiones;
        this.colores = colores;

        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int cantidad = vertices.size();

        if (cantidad == 0) {
            return;
        }

        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;

        int radio = Math.min(getWidth(), getHeight()) / 2 - 60;

        int[] posicionesX = new int[cantidad];
        int[] posicionesY = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            double angulo = 2 * Math.PI * i / cantidad;

            posicionesX[i] = centroX + (int) (radio * Math.cos(angulo));
            posicionesY[i] = centroY + (int) (radio * Math.sin(angulo));
        }

        g2.setColor(Color.BLACK);
        g2.setStroke(new java.awt.BasicStroke(2));

        for (int i = 0; i < cantidad; i++) {
            String vertice = vertices.get(i);

            for (String vecino : conexiones.get(vertice)) {
                int j = vertices.indexOf(vecino);

                if (j > i) {
                    g2.drawLine(
                            posicionesX[i],
                            posicionesY[i],
                            posicionesX[j],
                            posicionesY[j]
                    );
                }
            }
        }

        for (int i = 0; i < cantidad; i++) {
            String vertice = vertices.get(i);
            int color = colores.get(vertice);

            Color colorNodo = Color.getHSBColor(
                    (float) color / Math.max(1, cantidad),
                    0.75f,
                    0.9f
            );

            int x = posicionesX[i] - 22;
            int y = posicionesY[i] - 22;

            g2.setColor(colorNodo);
            g2.fillOval(x, y, 44, 44);

            g2.setColor(Color.BLACK);
            g2.drawOval(x, y, 44, 44);

            g2.drawString(
                    vertice,
                    posicionesX[i] - 5,
                    posicionesY[i] + 5
            );
        }
    }
}