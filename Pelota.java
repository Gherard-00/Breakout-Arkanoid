import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;

public class Pelota extends Entidad {
    private int screenWidth;
    private int screenHeight;

    public Pelota(int x, int y, int size, int screenWidth, int screenHeight) {
        super(x, y, size, size);
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.velX = -2;
        this.velY = -3;
    }

    @Override
    public void update() {
        x += velX;
        y += velY;

        if (x < 5) {
            x = 5;
            velX = -velX;
        }
        if (x > screenWidth - width - 10) {
            x = screenWidth - width - 10;
            velX = -velX;
        }
        if (y < 5) {
            y = 5;
            velY = -velY;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        GradientPaint gradient = new GradientPaint(x, y, Color.YELLOW, x + width, y + height, new Color(255, 165, 0));
        g.setPaint(gradient);
        g.fillOval(x, y, width, height);
    }

    public void invertirDireccionY() {
        velY = -velY;
    }

    public void invertirDireccionX() {
        velX = -velX;
    }

    public boolean cayoFueraDePantalla() {
        return y > screenHeight - 30;
    }

    public void reiniciarPosicion(int newX, int newY) {
        x = newX;
        y = newY;
    }

    public void ajustarDireccionSegunImpacto(int paddleCenter) {
        int ballCenter = x + width / 2;
        int hitPosition = ballCenter - paddleCenter;
        velX = hitPosition / 5;
        if (velX == 0) {
            velX = (x < paddleCenter) ? -1 : 1;
        }
        velY = -Math.abs(velY);
    }

    public void aumentarVelocidad(int nivel) {
        int signoX = (velX > 0) ? 1 : -1;
        velX = signoX * (2 + nivel);
        velY = -(3 + nivel);
    }

    public void resetearVelocidad() {
        velX = -2;
        velY = -3;
    }
}
