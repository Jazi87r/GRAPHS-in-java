package grafoso;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JFrame;

public class MostrarG extends JFrame {

    private int matrizAdyacencia[][];
    private char Letra [];

    public MostrarG() {
        setTitle("Grafo");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        int numVertices = matrizAdyacencia.length;
        int radioCirculo = 100;
        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;
        int cuadroSize = 20; // Tamaño del cuadro que muestra el peso
        Font font = new Font("Arial", Font.BOLD, 15);
        Font font1 = new Font("Arial", Font.CENTER_BASELINE, 12);
        String a ;
        // Dibujar los vértices como círculos
        
        for (int i = 1; i <= numVertices; i++) {
            double angulo = 2 * Math.PI * (i - 1) / numVertices;
            int x = (int) (centroX + Math.cos(angulo) * radioCirculo);
            int y = (int) (centroY + Math.sin(angulo) * radioCirculo);
            g.setColor(Color.BLACK);
           // g.drawOval(x - 25, y - 25, 50, 50); //ponerle borde 
            g.setColor(Color.GRAY);
            g.fillOval( x-25, y-25, 50, 50);
            g.setColor(Color.BLACK);
            g.setFont(font);
            a = String.valueOf(Letra[i-1]);
            g.drawString(a, x - 5, y + 5);
            
        }

        // Dibujar las aristas
        
        for (int i = 1; i <= numVertices; i++) {
            for (int j = 1; j <= numVertices; j++) {
                if (matrizAdyacencia[i-1][j-1] != 0 && matrizAdyacencia[i-1][j-1] != 999999999) {
                    double anguloI = 2 * Math.PI * (i - 1) / numVertices;
                    double anguloJ = 2 * Math.PI * (j - 1) / numVertices;
                    int x1 = (int) (centroX + Math.cos(anguloI) * radioCirculo);
                    int y1 = (int) (centroY + Math.sin(anguloI) * radioCirculo);
                    int x2 = (int) (centroX + Math.cos(anguloJ) * radioCirculo);
                    int y2 = (int) (centroY + Math.sin(anguloJ) * radioCirculo);
                    g.setColor(Color.RED);
                    g.drawLine(x1, y1, x2, y2);
                    
                    // Mostrar el peso en un cuadro
                    
                    String peso = String.valueOf(matrizAdyacencia[i-1][j-1]);
                    int posX = (x1 + x2) / 2 - cuadroSize / 2;
                    int posY = (y1 + y2) / 2 - cuadroSize / 2;
                    g.setFont(font1);
                    g.setColor(Color.WHITE);
                    g.fillRect(posX, posY, cuadroSize, cuadroSize); 
                    g.setColor(Color.BLACK);
                    g.drawRect(posX, posY, cuadroSize, cuadroSize); 
                    g.drawString(peso, posX + cuadroSize / 2 - 5, posY + cuadroSize / 2 + 5); 
                }
            }
        }
    }
    public void pintarGrafo(long[][] matrizAdyacencia, char Letra []) {
        this.matrizAdyacencia = new int [matrizAdyacencia.length][matrizAdyacencia[0].length];
        for (int i = 0; i < matrizAdyacencia.length; i++) {
            for (int j = 0; j <matrizAdyacencia[0].length; j++) {
                if (matrizAdyacencia[i][j]!=999999999){
                    this.matrizAdyacencia[i][j] = (int) matrizAdyacencia [i][j];
                }else{
                this.matrizAdyacencia [i][j] = 0;
                }
            }
        }
        
        this.Letra=Letra;
        repaint();
        setVisible(true);
    }
}
