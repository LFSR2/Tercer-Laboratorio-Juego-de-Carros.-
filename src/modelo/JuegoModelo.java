package modelo;

import java.awt.Color;

public class JuegoModelo {
    private final int[] CARRILES_X = {40, 120, 200, 280};
    
    private int jugadorX;
    private int jugadorY;
    private int indiceCarrilJugador;
    
    // posiciones de los tres carros enemigos
    private int enemigo1X, enemigo1Y;
    private int enemigo2X, enemigo2Y;
    private int enemigo3X, enemigo3Y;
    
    // colores para los tres carros enemigos
    private Color colorEnemigo1;
    private Color colorEnemigo2;
    private Color colorEnemigo3;
    
    private int puntos;
    private boolean juegoActivo;
    
    public JuegoModelo() {
        
        this.juegoActivo = true; 
        this.puntos = 0;
        
        this.indiceCarrilJugador = 2;
        this.jugadorX = CARRILES_X[indiceCarrilJugador];
        this.jugadorY = 600; 
        
        // reiniciar enemigos: asegurarnos de que salgan desde la parte de arriba
        // para que al inicar no se estrellen con el jugador
        this.enemigo1X = CARRILES_X[0];
        this.enemigo1Y = -100; // Bien arriba en el carril 0
        
        this.enemigo2X = CARRILES_X[2];
        this.enemigo2Y = -350; // Bien arriba en el carril 2
        
        this.enemigo3X = CARRILES_X[3];
        this.enemigo3Y = -600; // Bien arriba en el carril 3
        
        // generar colores diferente a los enemigos al iniciar
        generarColorAzarEnemigo(1);
        generarColorAzarEnemigo(2);
        generarColorAzarEnemigo(3);
    }
    
    public void moverJugador(int direccion) {
        if (!juegoActivo) return;
        int nuevoCarril = indiceCarrilJugador + direccion;
        if (nuevoCarril >= 0 && nuevoCarril <= 3) {
            indiceCarrilJugador = nuevoCarril;
            jugadorX = CARRILES_X[indiceCarrilJugador];
        }
    }
    
    public void avanzarTráfico() {
        if (!juegoActivo) return;
        
        // aumento de velocidad: Sube 3 pixeles  cada 100 puntos conseguidos
        int factorVelocidad = puntos / 100;
        int velocidad = 8 + (factorVelocidad * 3); 
        
        // mover los tres carros hacia abajo
        enemigo1Y += velocidad;
        enemigo2Y += velocidad;
        enemigo3Y += velocidad;
        
        // manejo de reinicio de cada uno  para mantener flujo constante
        if (enemigo1Y > 750) {
            enemigo1Y = -60;
            int carrilAzar = (int) (Math.random() * 4); // Aparece en cualquier carril
            enemigo1X = CARRILES_X[carrilAzar];
            puntos += 10;
            generarColorAzarEnemigo(1); 
        }
        
        if (enemigo2Y > 750) {
            enemigo2Y = -120; // Sale más rápido detrás
            int carrilAzar = (int) (Math.random() * 4);
            enemigo2X = CARRILES_X[carrilAzar];
            puntos += 10;
            generarColorAzarEnemigo(2); 
        }
        
        if (enemigo3Y > 750) {
            enemigo3Y = -180; 
            int carrilAzar = (int) (Math.random() * 4);
            enemigo3X = CARRILES_X[carrilAzar];
            puntos += 10;
            generarColorAzarEnemigo(3);
        }
        
        verificarColisiones();
    }
    
    private void verificarColisiones() {
        // confirmacion de choque para los carros enemigos
        if (jugadorX == enemigo1X && Math.abs(jugadorY - enemigo1Y) < 55) {
            juegoActivo = false;
        }
        if (jugadorX == enemigo2X && Math.abs(jugadorY - enemigo2Y) < 55) {
            juegoActivo = false;
        }
        if (jugadorX == enemigo3X && Math.abs(jugadorY - enemigo3Y) < 55) {
            juegoActivo = false;
        }
    }
    
    private void generarColorAzarEnemigo(int numeroEnemigo) {
        int r = (int)(Math.random() * 256);
        int g = (int)(Math.random() * 256);
        int b = (int)(Math.random() * 256);
        Color colorNuevo = new Color(r, g, b);
        
        if (numeroEnemigo == 1) {
            this.colorEnemigo1 = colorNuevo;
        } else if (numeroEnemigo == 2) {
            this.colorEnemigo2 = colorNuevo;
        } else {
            this.colorEnemigo3 = colorNuevo;
        }
    }
      
    public int getJugadorX() { return jugadorX; }
    public int getJugadorY() { return jugadorY; }
    public int getEnemigo1X() { return enemigo1X; }
    public int getEnemigo1Y() { return enemigo1Y; }
    public int getEnemigo2X() { return enemigo2X; }
    public int getEnemigo2Y() { return enemigo2Y; }
    public int getEnemigo3X() { return enemigo3X; }
    public int getEnemigo3Y() { return enemigo3Y; }
    public Color getColorEnemigo1() { return colorEnemigo1; }
    public Color getColorEnemigo2() { return colorEnemigo2; }
    public Color getColorEnemigo3() { return colorEnemigo3; }
    public int getPuntos() { return puntos; }
    public boolean isJuegoActivo() { return juegoActivo; }
}