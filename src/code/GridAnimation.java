package code;

import ds.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import javax.swing.*;

public class GridAnimation extends JPanel {

    GridModel model;
    BufferedImage image;
    float[][] depthBuffer ;

    public GridAnimation() {
        model = new GridModel();
        setFocusable(true);
        setupKeyBindings();
        // Create offscreen buffer
        image = new BufferedImage(
                model.WDT,
                model.HGT,
                BufferedImage.TYPE_INT_RGB
        );

        

        depthBuffer = new float[model.WDT][model.HGT];
                
               

        renderToBuffer();

        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

    }

    // Draw grid into BufferedImage
    private void renderToBuffer() {
        image = new BufferedImage(
                model.WDT,
                model.HGT,
                BufferedImage.TYPE_INT_RGB
        );
        for(float[] row : depthBuffer)
            {
                Arrays.fill(row,Float.MAX_VALUE);           
            } 
        

        
        //Triangle3 prev;
        for (Triangle3 m : model.t) {
            Triangle2 q = new Triangle2(new Point2(m.p[0].x, m.p[0].y), new Point2(m.p[1].x, m.p[1].y), new Point2(m.p[2].x, m.p[2].y), m.colorOf);
            q.recalculateBounds();

            for (int x = (int) q.l.x; (x < q.u.x) && (x < model.WDT); x++) {
                for (int y = (int) q.l.y; (y < q.u.y) && (y < model.HGT); y++) {
                    if ((x > 0) && (y > 0) && (x < model.WDT) && (y < model.HGT)) {
                        if (q.checkIfInside(new Point2(x, y))) {
                            if (depthBuffer[x][y] > m.findDepth(x, y)) {
                                image.setRGB(x, y, q.colorOf);
                                depthBuffer[x][y]= m.findDepth(x, y);
                            }
                        }
                    }

                }
            }
        }

    }

    private void setupKeyBindings() {
        InputMap im = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke("LEFT"), "left");
        im.put(KeyStroke.getKeyStroke("RIGHT"), "right");
        im.put(KeyStroke.getKeyStroke("UP"), "up");
        im.put(KeyStroke.getKeyStroke("DOWN"), "down");
        im.put(KeyStroke.getKeyStroke("W"), "w");
        im.put(KeyStroke.getKeyStroke("A"), "a");
        im.put(KeyStroke.getKeyStroke("S"), "s");
        im.put(KeyStroke.getKeyStroke("D"), "d");
        im.put(KeyStroke.getKeyStroke("C"), "c");
        im.put(KeyStroke.getKeyStroke("SPACE"), "space");

        am.put("left", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.turnLeft();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("right", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.turnRight();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("up", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.turnUp();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("down", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.turnDown();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("w", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveFront();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("a", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveLeft();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("s", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveBack();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("d", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveRight();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("c", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveUp();
                model.update();
                renderToBuffer();
                repaint();
            }
        });
        am.put("space", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                model.cam.moveDown();
                model.update();
                renderToBuffer();
                repaint();
            }
        });

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0,
                model.WDT,
                model.HGT,
                null);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("BufferedImage Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(10, 10);
        frame.add(new GridAnimation());
        frame.setVisible(true);
    }
}
