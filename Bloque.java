import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

public class Bloque extends Entidad {
    private Color color;
    private boolean destruido;

    public Bloque(int x, int y, int width, int height, Color color) {
        super(x, y, width, height);
        this.color = color;
        this.destruido = false;
    }

    @Override
    public void update() {
    }

    @Override
    public void draw(Graphics2D g) {
        if (!destruido) {
            g.setColor(color);
            g.fillRect(x, y, width, height);
            
            g.setStroke(new BasicStroke(3));
            g.setColor(Color.BLACK);
            g.drawRect(x, y, width, height);
        }
    }

    public boolean estaDestruido() {
        return destruido;
    }

    public void destruir() {
        destruido = true;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void restaurar() {
        destruido = false;
    }
}
