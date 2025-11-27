import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;

public class Barra extends Entidad {
    private int screenWidth;
    private int velocidadMovimiento;

    public Barra(int x, int y, int width, int height, int screenWidth) {
        super(x, y, width, height);
        this.screenWidth = screenWidth;
        this.velocidadMovimiento = 25;
    }

    @Override
    public void update() {
        x += velX;
        
        if (x < 5) {
            x = 5;
        }
        if (x > screenWidth - width - 10) {
            x = screenWidth - width - 10;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        GradientPaint gradient = new GradientPaint(x, y, new Color(0, 200, 0), x, y + height, new Color(0, 100, 0));
        g.setPaint(gradient);
        g.fillRoundRect(x, y, width, height, 10, 10);
    }

    public void moverIzquierda() {
        if (x > 5) {
            x -= velocidadMovimiento;
        }
    }

    public void moverDerecha() {
        if (x < screenWidth - width - 10) {
            x += velocidadMovimiento;
        }
    }

    public int getCentro() {
        return x + width / 2;
    }

    public void reiniciarPosicion(int newX) {
        x = newX;
    }
}
