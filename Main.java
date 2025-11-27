import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        Gameplay gamePlay = new Gameplay();
        
        frame.setBounds(10, 10, 700, 600);
        frame.setTitle("Breakout Arkanoid");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(gamePlay);
        frame.setVisible(true);
    }
}

class MapGenerator {
    public int map[][];
    public int brickWidth;
    public int brickHeight;
    private Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

    public MapGenerator(int row, int col) {
        map = new int[row][col];
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                map[i][j] = 1;
            }
        }
        brickWidth = 540 / col;
        brickHeight = 150 / row;
    }

    public void draw(Graphics2D g) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[0].length; j++) {
                if (map[i][j] > 0) {
                    g.setColor(colors[i % colors.length]);
                    g.fillRect(j * brickWidth + 80, i * brickHeight + 50, brickWidth, brickHeight);

                    g.setStroke(new BasicStroke(3));
                    g.setColor(Color.BLACK);
                    g.drawRect(j * brickWidth + 80, i * brickHeight + 50, brickWidth, brickHeight);
                }
            }
        }
    }

    public void setBrickValue(int value, int row, int col) {
        map[row][col] = value;
    }
}

class Gameplay extends JPanel implements KeyListener, ActionListener {
    private boolean play = false;
    private boolean gameStarted = false;
    private boolean waitingToContinue = false;
    private boolean gameOver = false;
    private boolean levelComplete = false;
    
    private int score = 0;
    private int totalBricks = 21;
    private int lives = 3;
    private int level = 1;

    private Timer timer;
    private int delay = 8;

    private int playerX = 310;
    private int paddleWidth = 100;

    private int ballposX = 120;
    private int ballposY = 350;
    private int ballXdir = -2;
    private int ballYdir = -3;
    private int ballSize = 20;

    private MapGenerator map;

    public Gameplay() {
        map = new MapGenerator(3, 7);
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(30, 30, 30));
        g2d.fillRect(0, 0, 700, 600);

        map.draw(g2d);

        g2d.setColor(new Color(255, 215, 0));
        g2d.fillRect(0, 0, 3, 592);
        g2d.fillRect(0, 0, 692, 3);
        g2d.fillRect(689, 0, 3, 592);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Puntos: " + score, 550, 30);
        g2d.drawString("Vidas: " + lives, 50, 30);
        g2d.drawString("Nivel: " + level, 300, 30);

        GradientPaint paddleGradient = new GradientPaint(playerX, 550, new Color(0, 200, 0), playerX, 558, new Color(0, 100, 0));
        g2d.setPaint(paddleGradient);
        g2d.fillRoundRect(playerX, 550, paddleWidth, 10, 10, 10);

        GradientPaint ballGradient = new GradientPaint(ballposX, ballposY, Color.YELLOW, ballposX + ballSize, ballposY + ballSize, new Color(255, 165, 0));
        g2d.setPaint(ballGradient);
        g2d.fillOval(ballposX, ballposY, ballSize, ballSize);

        if (!gameStarted) {
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.fillRect(100, 200, 500, 200);
            g2d.setColor(Color.CYAN);
            g2d.setFont(new Font("Arial", Font.BOLD, 40));
            g2d.drawString("BREAKOUT ARKANOID", 150, 270);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 20));
            g2d.drawString("Usa las flechas para mover la barra", 190, 320);
            g2d.drawString("Presiona ENTER para comenzar", 205, 360);
        }

        if (levelComplete) {
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.fillRect(150, 250, 400, 120);
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.BOLD, 35));
            g2d.drawString("Nivel " + level + " Completado!", 180, 300);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 18));
            g2d.drawString("Presiona ENTER para siguiente nivel", 195, 345);
        }

        if (waitingToContinue && !gameOver) {
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.fillRect(150, 250, 400, 120);
            g2d.setColor(Color.ORANGE);
            g2d.setFont(new Font("Arial", Font.BOLD, 30));
            g2d.drawString("Perdiste una vida!", 215, 300);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 18));
            g2d.drawString("Vidas restantes: " + lives, 270, 330);
            g2d.drawString("Presiona ENTER para continuar", 215, 355);
        }

        if (gameOver) {
            g2d.setColor(new Color(0, 0, 0, 180));
            g2d.fillRect(100, 200, 500, 200);
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 50));
            g2d.drawString("GAME OVER", 200, 280);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 25));
            g2d.drawString("Puntuacion Final: " + score, 230, 330);
            g2d.setFont(new Font("Arial", Font.PLAIN, 18));
            g2d.drawString("Presiona ENTER para reiniciar", 225, 375);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (play && gameStarted && !waitingToContinue && !gameOver && !levelComplete) {
            
            Rectangle ballRect = new Rectangle(ballposX, ballposY, ballSize, ballSize);
            Rectangle paddleRect = new Rectangle(playerX, 550, paddleWidth, 10);
            
            if (ballRect.intersects(paddleRect)) {
                int paddleCenter = playerX + paddleWidth / 2;
                int ballCenter = ballposX + ballSize / 2;
                int hitPosition = ballCenter - paddleCenter;
                
                ballXdir = hitPosition / 5;
                if (ballXdir == 0) ballXdir = (ballposX < paddleCenter) ? -1 : 1;
                ballYdir = -Math.abs(ballYdir);
            }

            brickCollision: for (int i = 0; i < map.map.length; i++) {
                for (int j = 0; j < map.map[0].length; j++) {
                    if (map.map[i][j] > 0) {
                        int brickX = j * map.brickWidth + 80;
                        int brickY = i * map.brickHeight + 50;
                        int brickWidth = map.brickWidth;
                        int brickHeight = map.brickHeight;

                        Rectangle brickRect = new Rectangle(brickX, brickY, brickWidth, brickHeight);

                        if (ballRect.intersects(brickRect)) {
                            map.setBrickValue(0, i, j);
                            totalBricks--;
                            score += 10 * level;

                            int ballCenterX = ballposX + ballSize / 2;
                            int ballCenterY = ballposY + ballSize / 2;
                            
                            boolean hitFromSide = (ballCenterX <= brickX || ballCenterX >= brickX + brickWidth);
                            
                            if (hitFromSide) {
                                ballXdir = -ballXdir;
                            } else {
                                ballYdir = -ballYdir;
                            }
                            break brickCollision;
                        }
                    }
                }
            }

            ballposX += ballXdir;
            ballposY += ballYdir;

            if (ballposX < 5) {
                ballposX = 5;
                ballXdir = -ballXdir;
            }
            if (ballposX > 670) {
                ballposX = 670;
                ballXdir = -ballXdir;
            }
            if (ballposY < 5) {
                ballposY = 5;
                ballYdir = -ballYdir;
            }

            if (ballposY > 570) {
                play = false;
                lives--;
                if (lives > 0) {
                    waitingToContinue = true;
                } else {
                    gameOver = true;
                }
            }

            if (totalBricks <= 0) {
                play = false;
                levelComplete = true;
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (playerX < 590) {
                playerX += 25;
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (playerX > 5) {
                playerX -= 25;
            }
        }
        
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!gameStarted) {
                gameStarted = true;
                play = true;
            } else if (levelComplete) {
                level++;
                int newDelay = delay - 1;
                if (newDelay < 3) newDelay = 3;
                delay = newDelay;
                timer.setDelay(delay);
                
                totalBricks = 21;
                map = new MapGenerator(3, 7);
                resetBallPosition();
                int speedBonus = level - 1;
                ballXdir = (ballXdir > 0 ? 1 : -1) * (2 + speedBonus);
                ballYdir = -(3 + speedBonus);
                
                levelComplete = false;
                play = true;
            } else if (gameOver) {
                lives = 3;
                score = 0;
                level = 1;
                totalBricks = 21;
                delay = 8;
                timer.setDelay(delay);
                map = new MapGenerator(3, 7);
                resetBallPosition();
                ballXdir = -2;
                ballYdir = -3;
                
                gameOver = false;
                play = true;
            } else if (waitingToContinue) {
                resetBallPosition();
                int speedBonus = level - 1;
                ballXdir = (ballXdir > 0 ? 1 : -1) * (2 + speedBonus);
                ballYdir = -(3 + speedBonus);
                
                waitingToContinue = false;
                play = true;
            }
        }
    }

    private void resetBallPosition() {
        playerX = 310;
        ballposX = 350;
        ballposY = 520;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyReleased(KeyEvent e) {}
}
