import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.*;

/**
 * Canvas modificado para la Práctica 5.
 * Soporta el dibujado de figuras y texto.
 */
public class Canvas {
    private static Canvas canvasSingleton;

    public static Canvas getCanvas() {
        if(canvasSingleton == null) {
            // Fondo verde tipo mesa de casino
            canvasSingleton = new Canvas("Mesa de Cartas", 600, 400, new Color(34, 139, 34));
        }
        canvasSingleton.setVisible(true);
        return canvasSingleton;
    }

    private JFrame frame;
    private CanvasPane canvas;
    private Graphics2D graphic;
    private Color backgroundColor;
    private Image canvasImage;
    private List<Object> objects;
    private HashMap<Object, ShapeDescription> shapes;
    
    private Canvas(String title, int width, int height, Color bgColor) {
        frame = new JFrame();
        canvas = new CanvasPane();
        frame.setContentPane(canvas);
        frame.setTitle(title);
        frame.setLocation(30, 30);
        canvas.setPreferredSize(new Dimension(width, height));
        backgroundColor = bgColor;
        frame.pack();
        objects = new ArrayList<Object>();
        shapes = new HashMap<Object, ShapeDescription>();
    }

    public void setVisible(boolean visible) {
        if(graphic == null) {
            Dimension size = canvas.getSize();
            canvasImage = canvas.createImage(size.width, size.height);
            graphic = (Graphics2D)canvasImage.getGraphics();
            graphic.setColor(backgroundColor);
            graphic.fillRect(0, 0, size.width, size.height);
            graphic.setColor(Color.black);
        }
        frame.setVisible(visible);
    }

    public void draw(Object referenceObject, String color, Shape shape) {
        objects.remove(referenceObject);
        objects.add(referenceObject);
        shapes.put(referenceObject, new ShapeDescription(shape, color));
        redraw();
    }

   // ---> MÉTODO PARA DIBUJAR TEXTO <---
    public void drawText(Object referenceObject, String color, String text, int x, int y) {
        objects.remove(referenceObject);
        objects.add(referenceObject);
        shapes.put(referenceObject, new ShapeDescription(text, color, x, y));
        redraw();
    }
 
    public void erase(Object referenceObject) {
        objects.remove(referenceObject);
        shapes.remove(referenceObject);
        redraw();
    }

    public void setForegroundColor(String colorString) {
        if(colorString.equals("red")) graphic.setColor(new Color(235, 25, 25));
        else if(colorString.equals("black")) graphic.setColor(Color.black);
        else if(colorString.equals("blue")) graphic.setColor(new Color(30, 75, 220));
        else if(colorString.equals("yellow")) graphic.setColor(new Color(255, 230, 0));
        else if(colorString.equals("green")) graphic.setColor(new Color(80, 160, 60));
        else if(colorString.equals("magenta")) graphic.setColor(Color.magenta);
        else if(colorString.equals("white")) graphic.setColor(Color.white);
        else graphic.setColor(Color.black);
    }

    public void wait(int milliseconds) {
        try { Thread.sleep(milliseconds); } catch (Exception e) {}
    }

    private void redraw() {
        erase();
        for(Object shape : objects) {
            shapes.get(shape).draw(graphic);
        }
        canvas.repaint();
    }
       
    private void erase() {
        Color original = graphic.getColor();
        graphic.setColor(backgroundColor);
        Dimension size = canvas.getSize();
        graphic.fill(new Rectangle(0, 0, size.width, size.height));
        graphic.setColor(original);
    }

    private class CanvasPane extends JPanel {
        @Override
        public void paint(Graphics g) {
            g.drawImage(canvasImage, 0, 0, null);
        }
    }
    
    // ---> CLASE INTERNA MODIFICADA PARA SOPORTAR TEXTO <---
    private class ShapeDescription {
        private Shape shape;
        private String colorString;
        private String text;
        private int x, y;

        public ShapeDescription(Shape shape, String color) {
            this.shape = shape;
            this.colorString = color;
        }

        public ShapeDescription(String text, String color, int x, int y) {
            this.text = text;
            this.colorString = color;
            this.x = x;
            this.y = y;
        }
            public void draw(Graphics2D graphic) {
            setForegroundColor(colorString);
            
            // ---> ESTO FUERZA A TU MAC A DIBUJAR EL TEXTO CORRECTAMENTE <---
            graphic.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            
            if (shape != null) {
                graphic.fill(shape);
            } else if (text != null) {
                graphic.setFont(new Font("SansSerif", Font.BOLD, 18));
                graphic.drawString(text, x, y);
            }
        }
    }
}