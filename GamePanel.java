import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int ANCHO = 700;
    private static final int ALTO = 600;
    private static final int FILAS_BLOQUES = 3;
    private static final int COLUMNAS_BLOQUES = 7;
    private static final Color[] COLORES_FILAS = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

    private Timer timer;
    private int delay;

    private Pelota pelota;
    private Barra barra;
    private ArrayList<Bloque> bloques;

    private int vidas;
    private int puntaje;
    private int nivel;
    private int bloquesRestantes;

    private boolean juegoIniciado;
    private boolean jugando;
    private boolean esperandoContinuar;
    private boolean gameOver;
    private boolean nivelCompletado;

    public GamePanel() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setFocusable(true);
        addKeyListener(this);
        setFocusTraversalKeysEnabled(false);

        inicializarJuego();

        delay = 8;
        timer = new Timer(delay, this);
        timer.start();
    }

    private void inicializarJuego() {
        vidas = 3;
        puntaje = 0;
        nivel = 1;

        juegoIniciado = false;
        jugando = false;
        esperandoContinuar = false;
        gameOver = false;
        nivelCompletado = false;

        crearEntidades();
    }

    private void crearEntidades() {
        barra = new Barra(310, 550, 100, 10, ANCHO);
        pelota = new Pelota(350, 520, 20, ANCHO, ALTO);
        crearBloques();
    }

    private void crearBloques() {
        bloques = new ArrayList<>();
        int anchoBloque = 540 / COLUMNAS_BLOQUES;
        int altoBloque = 150 / FILAS_BLOQUES;

        for (int i = 0; i < FILAS_BLOQUES; i++) {
            for (int j = 0; j < COLUMNAS_BLOQUES; j++) {
                int x = j * anchoBloque + 80;
                int y = i * altoBloque + 50;
                Color color = COLORES_FILAS[i % COLORES_FILAS.length];
                bloques.add(new Bloque(x, y, anchoBloque, altoBloque, color));
            }
        }
        bloquesRestantes = FILAS_BLOQUES * COLUMNAS_BLOQUES;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        dibujarFondo(g2d);
        dibujarBordes(g2d);
        dibujarHUD(g2d);

        for (Bloque bloque : bloques) {
            bloque.draw(g2d);
        }
        barra.draw(g2d);
        pelota.draw(g2d);

        dibujarPantallas(g2d);
    }

    private void dibujarFondo(Graphics2D g) {
        g.setColor(new Color(30, 30, 30));
        g.fillRect(0, 0, ANCHO, ALTO);
    }

    private void dibujarBordes(Graphics2D g) {
        g.setColor(new Color(255, 215, 0));
        g.fillRect(0, 0, 3, ALTO);
        g.fillRect(0, 0, ANCHO, 3);
        g.fillRect(ANCHO - 8, 0, 3, ALTO);
    }

    private void dibujarHUD(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Puntos: " + puntaje, 550, 30);
        g.drawString("Vidas: " + vidas, 50, 30);
        g.drawString("Nivel: " + nivel, 300, 30);
    }

    private void dibujarPantallas(Graphics2D g) {
        if (!juegoIniciado) {
            dibujarPantallaInicio(g);
        }
        if (nivelCompletado) {
            dibujarPantallaNivelCompletado(g);
        }
        if (esperandoContinuar && !gameOver) {
            dibujarPantallaPerdidaVida(g);
        }
        if (gameOver) {
            dibujarPantallaGameOver(g);
        }
    }

    private void dibujarPantallaInicio(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(100, 200, 500, 200);
        g.setColor(Color.CYAN);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("BREAKOUT ARKANOID", 150, 270);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Usa las flechas para mover la barra", 190, 320);
        g.drawString("Presiona ENTER para comenzar", 205, 360);
    }

    private void dibujarPantallaNivelCompletado(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(150, 250, 400, 120);
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 35));
        g.drawString("Nivel " + nivel + " Completado!", 180, 300);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.drawString("Presiona ENTER para siguiente nivel", 195, 345);
    }

    private void dibujarPantallaPerdidaVida(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(150, 250, 400, 120);
        g.setColor(Color.ORANGE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Perdiste una vida!", 215, 300);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.drawString("Vidas restantes: " + vidas, 270, 330);
        g.drawString("Presiona ENTER para continuar", 215, 355);
    }

    private void dibujarPantallaGameOver(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(100, 200, 500, 200);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("GAME OVER", 200, 280);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Puntuacion Final: " + puntaje, 230, 330);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        g.drawString("Presiona ENTER para reiniciar", 225, 375);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (jugando && juegoIniciado && !esperandoContinuar && !gameOver && !nivelCompletado) {
            actualizarLogica();
        }
        repaint();
    }

    private void actualizarLogica() {
        pelota.update();
        barra.update();

        verificarColisionBarra();
        verificarColisionBloques();
        verificarPelotaCaida();
        verificarNivelCompletado();
    }

    private void verificarColisionBarra() {
        if (pelota.getBounds().intersects(barra.getBounds())) {
            pelota.ajustarDireccionSegunImpacto(barra.getCentro());
        }
    }

    private void verificarColisionBloques() {
        for (Bloque bloque : bloques) {
            if (!bloque.estaDestruido() && pelota.getBounds().intersects(bloque.getBounds())) {
                bloque.destruir();
                bloquesRestantes--;
                puntaje += 10 * nivel;

                int centroX = pelota.getX() + pelota.getWidth() / 2;
                boolean golpeLateral = (centroX <= bloque.getX() || centroX >= bloque.getX() + bloque.getWidth());

                if (golpeLateral) {
                    pelota.invertirDireccionX();
                } else {
                    pelota.invertirDireccionY();
                }
                break;
            }
        }
    }

    private void verificarPelotaCaida() {
        if (pelota.cayoFueraDePantalla()) {
            jugando = false;
            vidas--;
            if (vidas > 0) {
                esperandoContinuar = true;
            } else {
                gameOver = true;
            }
        }
    }

    private void verificarNivelCompletado() {
        if (bloquesRestantes <= 0) {
            jugando = false;
            nivelCompletado = true;
        }
    }

    private void reiniciarPosiciones() {
        barra.reiniciarPosicion(310);
        pelota.reiniciarPosicion(350, 520);
    }

    private void pasarSiguienteNivel() {
        nivel++;
        int nuevoDelay = delay - 1;
        if (nuevoDelay < 3) nuevoDelay = 3;
        delay = nuevoDelay;
        timer.setDelay(delay);

        crearBloques();
        reiniciarPosiciones();
        pelota.aumentarVelocidad(nivel - 1);

        nivelCompletado = false;
        jugando = true;
    }

    private void reiniciarJuegoCompleto() {
        vidas = 3;
        puntaje = 0;
        nivel = 1;
        delay = 8;
        timer.setDelay(delay);

        crearBloques();
        reiniciarPosiciones();
        pelota.resetearVelocidad();

        gameOver = false;
        jugando = true;
    }

    private void continuarDespuesDePerdida() {
        reiniciarPosiciones();
        pelota.aumentarVelocidad(nivel - 1);

        esperandoContinuar = false;
        jugando = true;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            barra.moverDerecha();
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            barra.moverIzquierda();
        }

        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!juegoIniciado) {
                juegoIniciado = true;
                jugando = true;
            } else if (nivelCompletado) {
                pasarSiguienteNivel();
            } else if (gameOver) {
                reiniciarJuegoCompleto();
            } else if (esperandoContinuar) {
                continuarDespuesDePerdida();
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
