package controlador;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import modelo.JuegoModelo;
import modelo.ConexionBD;
import vista.JuegoVista;
import vista.GameOverVista; 

public class JuegoControlador implements KeyListener {
    private JuegoModelo modelo;
    private JuegoVista vista;
    private ConexionBD conexionBD;
    private String nombreJugador;
    private Timer bucleJuego; 

    public JuegoControlador(JuegoModelo modelo, JuegoVista vista, String nombreJugador) {
        this.modelo = modelo;
        this.vista = vista;
        this.nombreJugador = nombreJugador;
        this.conexionBD = new ConexionBD();

        //hacemos que la pista se vea gris
        this.vista.setVisible(true);
        this.vista.getPanelAutopista().addKeyListener(this);
        this.vista.getPanelAutopista().setFocusable(true); 
        this.vista.getPanelAutopista().requestFocusInWindow();
        
        // bucle del juego ejecutandose en segundo plano
        this.bucleJuego = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (modelo.isJuegoActivo()) {
                    modelo.avanzarTráfico(); 
                    actualizarPantallaVisual(); 
                } else {
                    // cuando el usuario pierde 
                    bucleJuego.stop(); 
                    
                    int puntosFinales = modelo.getPuntos();
                    
                    //  guardar los puntajes de los usuarios en mysql 
                    conexionBD.guardarPuntaje(nombreJugador, puntosFinales);
                    
                    //cerrar la ventana  autopista
                    vista.dispose();
                    
                    // abrir la pantalla de game over con el Top 3 mundial
                    GameOverVista pantallaFin = new GameOverVista(nombreJugador, puntosFinales);
                    pantallaFin.setVisible(true);
                }
            }
        });
        
        this.bucleJuego.start();
        actualizarPantallaVisual();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!modelo.isJuegoActivo()) return; // si choco no responde al teclado

        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_LEFT) {
            modelo.moverJugador(-1); 
        } else if (tecla == KeyEvent.VK_RIGHT) {
            modelo.moverJugador(1);  
        }

        actualizarPantallaVisual();
    }

    private void actualizarPantallaVisual() {
        //regenerar ubicación de los carros enemigos en tiempo real
        vista.repintarPista(
            modelo.getJugadorX(),
            modelo.getJugadorY(),
            modelo.getEnemigo1X(),
            modelo.getEnemigo1Y(),
            modelo.getEnemigo2X(),
            modelo.getEnemigo2Y(),
            modelo.getEnemigo3X(),
            modelo.getEnemigo3Y(),
            modelo.getPuntos(),
            modelo.getColorEnemigo1(),
            modelo.getColorEnemigo2(),
            modelo.getColorEnemigo3()
        );
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyReleased(KeyEvent e) {}
}