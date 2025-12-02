import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                DrawWindow();
            }
        });
    }

    public static void DrawWindow(){
        JFrame frame = new JFrame("Pong Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(800,650);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        frame.add(new drawComponents());
    }

}

class drawComponents extends JPanel implements Runnable {
    private int rightPaddleCoordinateY = 20;
    private int leftPaddleCoordinateY = 20;
    private int rightPaddleCoordinateX = 760;
    private int leftPaddleCoordinateX = 20;
    private int ballCoordinateX = 20;
    private int ballCoordinateY = 20;
    private int horizontalDirection = 1;
    private int verticalDirection = 1;

    leftPaddle leftPaddle = new leftPaddle();
    rightPaddle rightPaddle = new rightPaddle();
    Ball ball = new Ball();

    Thread gameThread;

    public drawComponents() {

        gameThread = new Thread(this);
        gameThread.start();
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    leftPaddleCoordinateY = leftPaddle.moveUp(leftPaddleCoordinateY);
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_S) {
                    leftPaddleCoordinateY = leftPaddle.moveDown(leftPaddleCoordinateY);
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    rightPaddleCoordinateY = rightPaddle.moveUp(rightPaddleCoordinateY);
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    rightPaddleCoordinateY = rightPaddle.moveDown(rightPaddleCoordinateY);
                    repaint();
                }
            }
        });
    }

    public void run() {
        while(true) {
            horizontalDirection = ball.checkHorizontalDirection(ballCoordinateX, horizontalDirection);
            ballCoordinateX = ball.moveBallCoordinateX(ballCoordinateX, horizontalDirection);
            verticalDirection = ball.checkVerticalDirection(ballCoordinateY, verticalDirection);
            ballCoordinateY = ball.moveBallCoordinateY(ballCoordinateY, verticalDirection);
            horizontalDirection = ball.checkCollisionRightPaddle(ballCoordinateX,ballCoordinateY,rightPaddleCoordinateX,rightPaddleCoordinateY,horizontalDirection);
            horizontalDirection = ball.checkCollisionLeftPaddle(ballCoordinateX, ballCoordinateY, leftPaddleCoordinateX, leftPaddleCoordinateY, horizontalDirection);
            repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                System.out.println("Se interrumpio el hilo");
            }
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        leftPaddle.draw(g,leftPaddleCoordinateX, leftPaddleCoordinateY);
        rightPaddle.draw(g, rightPaddleCoordinateX, rightPaddleCoordinateY);
        ball.draw(g, ballCoordinateX, ballCoordinateY);
    }
}

class leftPaddle {
    int width = 20;
    int height = 90;

    public void draw(Graphics g, int coordinateX, int coordinateY) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX, coordinateY, width, height);
    }

    public int moveUp(int coordinateY) {
        int moveY = coordinateY;
        if (coordinateY > 20) {
            moveY = coordinateY - 10;
        }
        return moveY;
    }

    public int moveDown(int coordinateY) {
        int moveY = coordinateY;
        if (coordinateY < 540) {
            moveY = coordinateY + 10;
        }
        return moveY;
    }
}

class rightPaddle {
    int width = 20;
    int height = 90;

    public void draw(Graphics g,int coordinateX, int coordinateY) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX,coordinateY,width,height);
    }

    public int moveUp(int coordinateY) {
        int moveY = coordinateY;
        if (coordinateY > 20) {
            moveY = coordinateY - 10;
        }
        return moveY;
    }

    public int moveDown(int coordinateY) {
        int moveY = coordinateY;
        if (coordinateY < 540) {
            moveY = coordinateY + 10;
        }
        return moveY;
    }
}

class Ball {
    int width = 25;
    int height = 25;

    public void draw(Graphics g, int coordinateX, int coordinateY){
        g.setColor(Color.BLACK);
        g.fillOval(coordinateX,coordinateY,width,height);
    }

    public int moveBallCoordinateX(int coordinateX, int horizontalDirection) {
        int moveX = coordinateX;
        if (horizontalDirection == 1) {
            moveX = coordinateX + 5;
        } else {
            moveX = coordinateX - 5;
        }
        return moveX;
    }

    public int moveBallCoordinateY(int coordinateY, int verticalDirection) {
        int moveY = coordinateY + 5;
        if (verticalDirection == 1) {
            moveY = coordinateY + 1;
        } else {
            moveY = coordinateY - 1;
        }
        return moveY;
    }

    public int checkVerticalDirection(int coordinateY, int verticalDirection) {
        int vDirection = verticalDirection;
        if (coordinateY == 630) {
            vDirection = -1;
        }
        else if (coordinateY == 10) {
            vDirection = 1;
        }
        return vDirection;
    }

    public int checkHorizontalDirection(int coordinateX, int horizontalDirection) {
        int hDirection = horizontalDirection;
        if (coordinateX == 780 ){
            hDirection = -1;
        }
        if (coordinateX == 10) {
            hDirection = 1;
        }
        return hDirection;
    }

    public int checkCollisionRightPaddle(int ballCoordinateX, int ballCoordinateY, int rightPaddleCoordinateX, int rightPaddleCoordinateY, int ballDirection) {
       int direction = ballDirection;

        if (ballCoordinateX == rightPaddleCoordinateX - 10){
            for (int i = 0; i < 90; i++) {
                if (ballCoordinateY == rightPaddleCoordinateY + i) {
                    direction = -1;
                }
            }
        }
        return direction;
    }

    public int checkCollisionLeftPaddle(int ballCoordinateX, int ballCoordinateY, int leftPaddleCoordinateX, int leftPaddleCoordinateY, int ballDirection) {
       int direction = ballDirection;

        if (ballCoordinateX == leftPaddleCoordinateX + 10){
            for (int i = 0; i < 90; i++) {
                if (ballCoordinateY == leftPaddleCoordinateY + i) {
                    direction = 1;
                }
            }
        }
        return direction;
    }
}