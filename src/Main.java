import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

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
    int keyState;

    public drawComponents() {

        gameThread = new Thread(this);
        setFocusable(true);

       gameThread.start();
    }

    public void run() {

        Action pressedUpAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                keyState = 2;
            }
        };

        Action pressedDownAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                keyState = 1;
            }
        };
        Action pressedWAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                keyState = 3;
            }
        };

        Action pressedSAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                keyState = 4;
            }
        };
        Action releasedAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                keyState = 0;
            }
        };

        //rightPaddle
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0, false), "upPressed");
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0, true), "upReleased");
        this.getActionMap().put("upPressed", pressedUpAction);
        this.getActionMap().put("upReleased", releasedAction);
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0 , false), "downPressed");
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0 , true), "downReleased");
        this.getActionMap().put("downPressed", pressedDownAction);
        this.getActionMap().put("downReleased", releasedAction);

        //leftPaddle
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, false), "WPressed");
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, true), "WReleased");
        this.getActionMap().put("WPressed", pressedWAction);
        this.getActionMap().put("WReleased", releasedAction);
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0 , false), "SPressed");
        this.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0 , true), "SReleased");
        this.getActionMap().put("SPressed", pressedSAction);
        this.getActionMap().put("SReleased", releasedAction);

        while(true) {

            game.ball.moveBallCoordinateX();
            game.ball.moveBallCoordinateY();
            game.ball.checkVerticalDirection();
            game.ball.checkCollisionLeftPaddle(game.leftPaddle.getCoordinateX(), game.leftPaddle.getCoordinateY());
            game.ball.checkCollisionRightPaddle(game.rightPaddle.getCoordinateX(), game.rightPaddle.getCoordinateY());
            game.checkPointsPlayerB();
            game.checkPointsPlayerA();

            switch (keyState) {
                case 1:
                    game.rightPaddle.moveDown();
                    break;
                case 2:
                    game.rightPaddle.moveUp();
                    break;
                case 3:
                    game.leftPaddle.moveUp();
                    break;
                case 4:
                    game.leftPaddle.moveDown();
                    break;
            }

            repaint();
            try {
                Thread.sleep(20);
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
        game.lineDivider.draw(g);
    }
}

class leftPaddle {
    private int coordinateY;
    private int coordinateX;
    private int width;
    private int height;
    private Rectangle leftPaddleHitbox;

    public leftPaddle(int coordinateX, int coordinateY, int width, int height) {
       this.coordinateX = coordinateX;
       this.coordinateY = coordinateY;
       this.width = width;
       this.height = height;
       this.leftPaddleHitbox = new Rectangle(coordinateX, coordinateY, width, height);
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

    public Rectangle getHitbox() {
        return leftPaddleHitbox;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX, coordinateY , width, height);
    }

    public void  moveUp() {
        if (coordinateY > 20) {
            coordinateY = coordinateY - 10;
            leftPaddleHitbox.setLocation(coordinateX,coordinateY);
        }
    }

    public void moveDown() {
        if (coordinateY< 540) {
            coordinateY = coordinateY + 10;
            leftPaddleHitbox.setLocation(coordinateX,coordinateY);
        }
    }
}

class rightPaddle {
    private int coordinateY;
    private int coordinateX;
    private int width;
    private int height;
    private Rectangle rightPaddleHitbox;

    public rightPaddle(int coordinateX, int coordinateY, int width, int height) {
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.width = width;
        this.height = height;
        this.rightPaddleHitbox = new Rectangle(coordinateX, coordinateY, width, height);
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

    public Rectangle getHitbox() {
        return rightPaddleHitbox;
    }


    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(coordinateX,coordinateY,width,height);
    }

    public void moveUp() {
        if (coordinateY > 20) {
            coordinateY = coordinateY - 10;
            rightPaddleHitbox.setLocation(coordinateX,coordinateY);
        }
    }

    public void moveDown() {
        if (coordinateY < 540) {
            coordinateY = coordinateY + 10;
            rightPaddleHitbox.setLocation(coordinateX,coordinateY);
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
    private int ballSpeed = 5;
    private int previousCoordinateX;
    private leftPaddle leftPaddle;
    private rightPaddle rightPaddle;
    private Rectangle ballHitbox;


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

    public Rectangle getBallHitbox(){
        return ballHitbox;
    }


    public Ball(int coordinateX, int coordinateY, int width, int height, int horizontalDirection, int verticalDirection, rightPaddle rightPaddle, leftPaddle leftPaddle) {
       this.coordinateX = coordinateX;
       this.coordinateY = coordinateY;
       this.width = width;
       this.height = height;
       this.horizontalDirection = horizontalDirection;
       this.verticalDirection = verticalDirection;
       this.rightPaddle = rightPaddle;
       this.leftPaddle = leftPaddle;
       this.ballHitbox = new Rectangle(coordinateX, coordinateY, width, height);
    }

    public void draw(Graphics g){
        g.setColor(Color.BLACK);
        g.fillOval(coordinateX,coordinateY,width,height);
    }

    public void moveBallCoordinateX() {
        if (horizontalDirection == 1) {
            coordinateX = coordinateX + ballSpeed;
            ballHitbox.setLocation(coordinateX,coordinateY);
            previousCoordinateX = coordinateX;
        } else {
            coordinateX = coordinateX - ballSpeed;
            ballHitbox.setLocation(coordinateX,coordinateY);
            previousCoordinateX = coordinateX;
        }
    }

    public void moveBallCoordinateY() {
        if (verticalDirection == 1) {
            coordinateY = coordinateY + ballSpeed;
            ballHitbox.setLocation(coordinateX,coordinateY);

        } else if (verticalDirection == -1) {
            coordinateY = coordinateY - ballSpeed;
            ballHitbox.setLocation(coordinateX,coordinateY);
        }

    }

    public void checkVerticalDirection() {
       if (coordinateY >= 630) {
            verticalDirection = -1;
        }
        else if (coordinateY <= 10) {
            verticalDirection = 1;
        }

    }

    public int getRandomCoordinate(int min, int max) {
        return (int) (Math.random() * (max-min) + min);
    }
    public void resetBall() {
        if (((previousCoordinateX <= 0) && (coordinateX <= 0) || (previousCoordinateX >= 800) && (coordinateX >= 800))) {
            System.out.println(coordinateX);
            coordinateX = getRandomCoordinate(300,500);
            coordinateY = getRandomCoordinate(225, 425);
            Random rand = new Random();
            horizontalDirection = rand.nextBoolean() ? 1 : -1;
            ballHitbox.setLocation(coordinateX,coordinateY);
            ballSpeed = 5;
        }
        //collision with the borders improve it by making borders with hitbox.
        /*
        if ((leftBorderHitbox.intersects(ballHitbox)) ||  (rightBorderHitbox.intersects(ballHitbox)) || (coordinateX <= 0) || (coordinateX >=800)) {
            coordinateX = getRandomCoordinate(300,500);
            coordinateY = getRandomCoordinate(225, 425);
            Random rand = new Random();
            horizontalDirection = rand.nextBoolean() ? 1 : -1;
            ballHitbox.setLocation(coordinateX,coordinateY);
            ballSpeed = 5;
            speedValue = 1;
        }
         */
    }

    public void checkCollisionRightPaddle(int rightPaddleCoordinateX, int rightPaddleCoordinateY) {
        if (rightPaddle.getHitbox().intersects(ballHitbox)) {
            horizontalDirection = -1;
            if (ballSpeed < 25){
                ballSpeed += 3;
            }
            System.out.println(ballSpeed);
            Point rightPaddlePoint  = rightPaddle.getHitbox().getLocation();
            if ((coordinateY > rightPaddlePoint.getY() + 30) && (coordinateY < rightPaddlePoint.getY()+60)) {
                //medio
                System.out.println("medio");
                verticalDirection = 0;
            }
            else if (coordinateY < rightPaddlePoint.getY() + 30){
                //top
                System.out.println("top");
                verticalDirection = -1;
            }
            else if (coordinateY > rightPaddlePoint.getY() + 60) {
                //bottom
                System.out.println("bottom");
                verticalDirection = 1;
            }
        }
    }

    public void checkCollisionLeftPaddle(int leftPaddleCoordinateX, int leftPaddleCoordinateY) {
        if (leftPaddle.getHitbox().intersects(ballHitbox)) {
            horizontalDirection = 1;
            if (ballSpeed < 25){
                ballSpeed += 3;
            }
            System.out.println(ballSpeed);
            System.out.println("colision");
            Point leftPaddlePoint  = leftPaddle.getHitbox().getLocation();
            if ((coordinateY > leftPaddlePoint.getY() + 30) && (coordinateY < leftPaddlePoint.getY()+60)) {
                //medio
                System.out.println("medio");
                verticalDirection = 0;
            }
            else if (coordinateY < leftPaddlePoint.getY() + 30){
                //top
                System.out.println("top");
                verticalDirection = -1;
            }
            else if (coordinateY > leftPaddlePoint.getY() + 60) {
                //bottom
                System.out.println("bottom");
                verticalDirection = 1;
            }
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

class lineDivider {
    int x;
    int y;
    int width;
    int height;

    public lineDivider(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        for (int i = 0; i <= 650 ; i = i+40) {
            g.fillRect(x, y + i, width,height);
        }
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
    Ball ball = new Ball(40,20,20,20,1,1, rightPaddle, leftPaddle);
    rightScore rightScore = new rightScore(700,600, this);
    leftScore leftScore = new leftScore(65, 600, this);
    lineDivider lineDivider = new lineDivider(400,10,15,15);

    public void checkPointsPlayerA() {
         if (ball.getCoordinateX() <= 0) {
            pointsPlayerA = pointsPlayerA + 1;
            System.out.println("El jugador A anoto un punto. Puntos: " + pointsPlayerA);
            ball.resetBall();
        }
    }

    public void checkPointsPlayerB() {
        if (ball.getCoordinateX() >= 800) {
            pointsPlayerB = pointsPlayerB +  1;
            System.out.println("El jugador B anoto un punto. Puntos: " + pointsPlayerB);
            ball.resetBall();
        }
    }
}