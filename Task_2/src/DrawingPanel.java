import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class DrawingPanel extends JPanel {

    private static final int WIDTH = 900;
    private static final int HEIGHT = 620;

    private final BufferedImage buffer;
    private final PixelWriter writer;
    private final List<Shape> shapes = new ArrayList<>();

    public DrawingPanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        buffer = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);

        writer = (x, y, color) -> {
            if (x >= 0 && x < buffer.getWidth() && y >= 0 && y < buffer.getHeight()) {
                buffer.setRGB(x, y, color.getRGB());
            }
        };

        buildScene();
        draw();
    }

    private void buildScene() {
        shapes.add(new GradientFilledEllipse(220, 300, 150, 90,
                new Color(255, 241, 118),
                new Color(230, 81, 0)));

        shapes.add(new GradientOutlineEllipse(560, 300, 170, 100,
                new Color(0, 105, 92),
                new Color(128, 222, 234)));

        shapes.add(new CircleShape(790, 150, 70,
                new Color(233, 30, 99),
                new Color(49, 27, 146)));

        shapes.add(new SolidEllipse(790, 470, 90, 45,
                new Color(94, 53, 177)));

        shapes.add(new GradientOutlineEllipse(220, 500, 120, 60,
                new Color(255, 213, 79),
                new Color(94, 53, 177)));
    }

    private void draw() {
        paintBackground(new Color(245, 246, 250));
        for (Shape shape : shapes) {
            shape.render(writer);
        }
    }

    private void paintBackground(Color background) {
        int rgb = background.getRGB();
        for (int y = 0; y < buffer.getHeight(); y++) {
            for (int x = 0; x < buffer.getWidth(); x++) {
                buffer.setRGB(x, y, rgb);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(buffer, 0, 0, null);

        graphics.setColor(new Color(45, 45, 45));
        graphics.setFont(new Font("SansSerif", Font.BOLD, 14));
        graphics.drawString("Растеризация эллипсов (ООП + полиморфизм)", 40, 40);

        graphics.setFont(new Font("SansSerif", Font.PLAIN, 12));
        int y = 60;
        for (Shape shape : shapes) {
            graphics.drawString("• " + shape.describe(), 40, y);
            y += 16;
        }
    }
}