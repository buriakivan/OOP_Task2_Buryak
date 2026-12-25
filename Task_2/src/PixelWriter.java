import java.awt.Color;

@FunctionalInterface
public interface PixelWriter {
    void putPixel(int x, int y, Color color);
}