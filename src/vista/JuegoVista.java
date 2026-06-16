package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;

public class JuegoVista extends JFrame {
    
    private JPanel panelAutopista; 
    private JLabel lblMarcador;
    
    // Contenedores para los carros
    private JPanel carJugador;
    private JPanel carEnemigo1;
    private JPanel carEnemigo2;
    private JPanel carEnemigo3;

    // variables para almacenar el nombre del piloto y el puntaje
    private String nombrePiloto;
    private int puntosActuales = 0;

    //  constructor ahora recibe el nombre del piloto
    public JuegoVista(String nombrePiloto) {
        this.nombrePiloto = nombrePiloto; // se guardamos el nombre del piloto que viene de PilotoVista

        setTitle("Juego Carros - Piloto: " + nombrePiloto); // se pone el nombre en el titulo de la ventana
        setSize(400, 750); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setResizable(false); 

        panelAutopista = new JPanel();
        panelAutopista.setBackground(Color.DARK_GRAY); 
        panelAutopista.setLayout(null); 

        // Marcador SCORE
        lblMarcador = new JLabel("SCORE: 0");
        lblMarcador.setFont(new Font("Arial", Font.BOLD, 16));
        lblMarcador.setForeground(Color.WHITE); 
        lblMarcador.setBounds(20, 10, 200, 25); 
        panelAutopista.add(lblMarcador);

        // linea amarilla carretera
        for (int i = 0; i < 750; i += 40) {
            JLabel guion = new JLabel("-");
            guion.setForeground(Color.YELLOW); 
            guion.setFont(new Font("Arial", Font.BOLD, 25));
            guion.setBounds(192, i, 20, 30);
            panelAutopista.add(guion);
        }

         //creacion  carros
        carJugador = crearCarroConRuedas(Color.BLACK);
        carJugador.setBounds(200, 600, 54, 60); 
        panelAutopista.add(carJugador);

        carEnemigo1 = crearCarroConRuedas(Color.RED);
        carEnemigo1.setBounds(40, -60, 54, 60);
        panelAutopista.add(carEnemigo1);

        carEnemigo2 = crearCarroConRuedas(Color.BLUE);
        carEnemigo2.setBounds(200, -250, 54, 60);
        panelAutopista.add(carEnemigo2);

        carEnemigo3 = crearCarroConRuedas(Color.ORANGE);
        carEnemigo3.setBounds(280, -450, 54, 60);
        panelAutopista.add(carEnemigo3);

        add(panelAutopista);

        panelAutopista.revalidate(); 
        panelAutopista.repaint();    
        panelAutopista.requestFocusInWindow(); 
    }

     // un cuadro central de color + 4 cuadritos negros a los lados diseño del carro.
    private JPanel crearCarroConRuedas(Color colorChasis) {
        JPanel carro = new JPanel();
        carro.setLayout(null);
        carro.setOpaque(false); 
        
        //Cuadrado central chasis
        JLabel chasis = new JLabel();
        chasis.setBackground(colorChasis);
        chasis.setOpaque(true);
        chasis.setBounds(10, 0, 34, 60); 
        carro.add(chasis);

        // Las 4 ruedas  en los laterales
        int[] posicionesY = {8, 42}; 
        for (int y : posicionesY) {
            JLabel ruedaIzq = new JLabel();
            ruedaIzq.setBackground(Color.BLACK);
            ruedaIzq.setOpaque(true);
            ruedaIzq.setBounds(0, y, 10, 10); 
            carro.add(ruedaIzq);

            JLabel ruedaDer = new JLabel();
            ruedaDer.setBackground(Color.BLACK);
            ruedaDer.setOpaque(true);
            ruedaDer.setBounds(44, y, 10, 10); 
            carro.add(ruedaDer);
        }

        return carro;
    }

    private void actualizarColorEnemigo(JPanel carroEnemigo, Color nuevoColor) {
        if (carroEnemigo.getComponentCount() > 0) {
            carroEnemigo.getComponent(0).setBackground(nuevoColor);
        }
    }

    // repintado de posiciones y colores que usa el Controlador
    public void repintarPista(int jugX, int jugY, int ene1X, int ene1Y, int ene2X, int ene2Y, int ene3X, int ene3Y, int pts, Color colE1, Color colE2, Color colE3) {
    // se guarda el puntaje en la variable global para tener el registro al chocar 
        this.puntosActuales = pts;

        carJugador.setBounds(jugX, jugY, 54, 60);
        
        carEnemigo1.setBounds(ene1X, ene1Y, 54, 60);
        actualizarColorEnemigo(carEnemigo1, colE1);
        
        carEnemigo2.setBounds(ene2X, ene2Y, 54, 60);
        actualizarColorEnemigo(carEnemigo2, colE2);
        
        carEnemigo3.setBounds(ene3X, ene3Y, 54, 60);
        actualizarColorEnemigo(carEnemigo3, colE3);
        
        lblMarcador.setText("SCORE: " + pts);
    }

    public JPanel getPanelAutopista() {
        return panelAutopista;
    }

    // metodo getter para que el controlador pueda saber el usuario que juega y los puntos lleva
    public String getNombrePiloto() {
        return nombrePiloto;
    }

    public int getPuntosActuales() {
        return puntosActuales;
    }
}