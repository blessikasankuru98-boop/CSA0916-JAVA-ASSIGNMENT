
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawingPad extends Frame implements MouseListener {

    ArrayList<Point> points = new ArrayList<>();

    Label counterLabel;
    int clickCount = 0;

    public DrawingPad() {

        setTitle("Java Mouse Drawing Pad");
        setSize(700, 500);
        setLayout(new BorderLayout());

        counterLabel = new Label("Mouse Clicks: 0", Label.CENTER);
        counterLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(counterLabel, BorderLayout.SOUTH);

        addMouseListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        points.add(new Point(e.getX(), e.getY()));

        clickCount++;

        counterLabel.setText("Mouse Clicks: " + clickCount);

        repaint();
    }

    @Override
    public void paint(Graphics g) {

        super.paint(g);

        g.setColor(Color.BLUE);

        for (Point point : points) {
            g.fillOval(point.x - 5, point.y - 5, 10, 10);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    public static void main(String[] args) {

        new DrawingPad();
    }
}

