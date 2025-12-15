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
    Game game = new Game(0,0);
    Thread gameThread;

    public drawComponents() {

        gameThread = new Thread(this);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    game.leftPaddle.moveUp();
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_S) {
                    //leftPaddleCoordinateY = leftPaddle.moveDown(leftPaddleCoordinateY);
                    game.leftPaddle.moveDown();
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    //rightPaddleCoordinateY = rightPaddle.moveUp(rightPaddleCoordinateY);
                    game.rightPaddle.moveUp();
                    repaint();
                } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    //rightPaddleCoordinateY = rightPaddle.moveDown(rightPaddleCoordinateY);
                    game.rightPaddle.moveDown();
                    repaint();
                }
            }
        });
        gameThread.start();
    }

    public void run() {
        while(true) {

            game.ball.moveBallCoordinateX();
            game.ball.moveBallCoordinateY();
            game.ball.checkVerticalDirection();
            game.ball.checkCollisionLeftPaddle(game.leftPaddle.getCoordinateX(), game.leftPaddle.getCoordinateY());
            game.ball.checkCollisionRightPaddle(game.rightPaddle.getCoordinateX(), game.rightPaddle.getCoordinateY());
            game.checkPointsPlayerB();
            game.checkPointsPlayerA();

            /*
            pointsPlayerA = ball.checkPointsPlayerA(ballCoordinateX, pointsPlayerA);
            pointsPlayerB = ball.checkPointsPlayerB(ballCoordinateX, pointsPlayerB);
            ballCoordinateX = ball.moveBallCoordinateX(ballCoordinateX, horizontalDirection);
            verticalDirection = ball.checkVerticalDirection(ballCoordinateY, verticalDirection);
            ballCoordinateY = ball.moveBallCoordinateY(ballCoordinateY, verticalDirection);
            horizontalDirection = ball.checkCollisionRightPaddle(ballCoordinateX,ballCoordinateY,rightPaddleCoordinateX,rightPaddleCoordinateY,horizontalDirection);
            horizontalDirection = ball.checkCollisionLeftPaddle(ballCoordinateX, ballCoordinateY, leftPaddleCoordinateX, leftPaddleCoordinateY, horizontalDirection);
            */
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
        game.leftPaddle.draw(g);
        game.rightPaddle.draw(g);
        game.ball.draw(g);
        game.rightScore.draw(g);
        game.leftScore.draw(g);
    }
}

class leftPaddle {
    private int coordinateY;
    private int coordinateX;
    private int width;
    private int height;

    public leftPaddle(int coordinateX, int coordinateY, int width, int height) {
       this.coordinateX = coordinateX;
       this.coordinateY = coordinateY;
       this.width = width;
       this.height = height;
    }

    public int getCoordinateY() {
        return coordinateY;
    }

    public int getCoordinateX() {
        return coordinateX;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX, coordinateY , width, height);
    }

    public void  moveUp() {
        if (coordinateY > 20) {
            coordinateY = coordinateY - 10;
        }
    }

    public void moveDown() {
        if (coordinateY< 540) {
            coordinateY = coordinateY + 10;
        }
    }
}

class rightPaddle {
    private int coordinateY;
    private int coordinateX;
    private int width;
    private int height;

    public rightPaddle(int coordinateX, int coordinateY, int width, int height) {
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.width = width;
        this.height = height;
    }

    public int getCoordinateY() {
        return coordinateY;
    }

    public int getCoordinateX() {
        return coordinateX;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX,coordinateY,width,height);
    }

    public void moveUp() {
        if (coordinateY > 20) {
            coordinateY = coordinateY - 10;
        }
    }

    public void moveDown() {
        if (coordinateY < 540) {
            coordinateY = coordinateY + 10;
        }
    }
}

class Ball {
    private int coordinateX;
    private int coordinateY;
    private int width;
    private int height;
    private int horizontalDirection;
    private int verticalDirection;
    private int rightPaddleCoordinateX;
    private int rightPaddleCoordinateY;
    private int leftPaddleCoordinateX;
    private int leftPaddleCoordinateY;
    private int ballSpeed = 5;

    public int getCoordinateX() {
        return coordinateX;
    }

    public int getCoordinateY() {
        return coordinateY;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getHorizontalDirection() {
        return horizontalDirection;
    }

    public int getVerticalDirection() {
        return verticalDirection;
    }

    public Ball(int coordinateX, int coordinateY, int width, int height, int horizontalDirection, int verticalDirection, int rightPaddleCoordinateX, int rightPaddleCoordinateY, int leftPaddleCoordinateY, int leftPaddleCoordinateX) {
       this.coordinateX = coordinateX;
       this.coordinateY = coordinateY;
       this.width = width;
       this.height = height;
       this.horizontalDirection = horizontalDirection;
       this.verticalDirection = verticalDirection;
       this.rightPaddleCoordinateX = rightPaddleCoordinateX;
       this.rightPaddleCoordinateY = rightPaddleCoordinateY;
       this.leftPaddleCoordinateY = leftPaddleCoordinateY;
       this.leftPaddleCoordinateX = leftPaddleCoordinateX;
    }

    public void draw(Graphics g){
        g.setColor(Color.BLACK);
        g.fillOval(coordinateX,coordinateY,width,height);
    }

    public void moveBallCoordinateX() {
        if (horizontalDirection == 1) {
            coordinateX = coordinateX + ballSpeed;
        } else {
            coordinateX = coordinateX - ballSpeed;
        }
    }

    public void moveBallCoordinateY() {
        if (verticalDirection == 1) {
            coordinateY = coordinateY + 1;
        } else {
            coordinateY = coordinateY - 1;
        }
    }

    public void checkVerticalDirection() {
        if (coordinateY == 630) {
            verticalDirection = -1;
        }
        else if (coordinateY == 10) {
            verticalDirection = 1;
        }
    }

    public void resetBall() {
        if(coordinateX >= 780 || coordinateX <= 10) {
            coordinateX = 40;
            coordinateY = 20;
            horizontalDirection = 1;
            ballSpeed = 5;
        }
        else if (coordinateX == 10) {
            coordinateX = 20;
            coordinateY = 20;
            horizontalDirection = -1;
            ballSpeed = 5;
        }
    }

    public void checkCollisionRightPaddle(int rightPaddleCoordinateX, int rightPaddleCoordinateY) {
        if (coordinateX == rightPaddleCoordinateX - 10){
            for (int i = 0; i < 90; i++) {
                if (coordinateY == rightPaddleCoordinateY + i) {
                    horizontalDirection = -1;
                }
            }
            ballSpeed+=5;
        }
    }

    public void checkCollisionLeftPaddle(int leftPaddleCoordinateX, int leftPaddleCoordinateY) {
        if (coordinateX == leftPaddleCoordinateX + 10){
            for (int i = 0; i < 90; i++) {
                if (coordinateY == leftPaddleCoordinateY + i) {
                    horizontalDirection = 1;
                }
            }
            ballSpeed+=5;
        }
    }
}

class rightScore {
    int x;
    int y;
    Game game;

    public rightScore(int x, int y, Game game){
        this.x = x;
        this.y = y;
        this.game = game;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        Font f = new Font("Arial", Font.BOLD, 50);
        g.setFont(f);
        g.drawString(Integer.toString(game.getPointsPlayerB()), x, y);
    }
}

class leftScore {
    int x;
    int y;
    Game game;

    public leftScore(int x, int y, Game game){
        this.x = x;
        this.y = y;
        this.game = game;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        Font f = new Font("Arial", Font.BOLD, 50);
        g.setFont(f);
        g.drawString(Integer.toString(game.getPointsPlayerA()), x, y);
    }
}

class Game {

    private int pointsPlayerA;
    private int pointsPlayerB;

    public Game(int pointsPlayerA, int pointsPlayerB) {
        this.pointsPlayerA = pointsPlayerA;
        this.pointsPlayerB = pointsPlayerB;
    }

    public int getPointsPlayerB() {
        return pointsPlayerB;
    }

    public int getPointsPlayerA() {
        return pointsPlayerA;
    }

    leftPaddle leftPaddle = new leftPaddle(20,20,20,90);
    rightPaddle rightPaddle = new rightPaddle(760,20, 20, 90);
    Ball ball = new Ball(40,20,25,25,1,1, rightPaddle.getCoordinateX(), rightPaddle.getCoordinateY(), leftPaddle.getCoordinateY(), leftPaddle.getCoordinateX());
    rightScore rightScore = new rightScore(700,600, this);
    leftScore leftScore = new leftScore(65, 600, this);

    public void checkPointsPlayerA() {
        if (ball.getCoordinateX() >= 780) {
            pointsPlayerA = pointsPlayerA + 1;
            System.out.println("El jugador A anoto un punto. Puntos: " + pointsPlayerA);
            ball.resetBall();
        }
    }

    public void checkPointsPlayerB() {
        if (ball.getCoordinateX() <= 10) {
            pointsPlayerB = pointsPlayerB +  1;
            System.out.println("El jugador B anoto un punto. Puntos: " + pointsPlayerB);
            ball.resetBall();
        }
    }
}