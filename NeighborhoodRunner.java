import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

BurgerPainter e = new BurgerPainter();
    // Paint the burger.
    e.paintBurger();
ShakePainter y = new ShakePainter();
    // Move to the desired position.
    y.move();
    y.move();
    y.move();
    y.move();
    y.move();
    y.move();
    y.turnRight();
    y.move();
    y.move();
    y.move();
    y.move();
    y.move();
    y.turnLeft();
    // Paint the shake.
    y.paintShake();
  }
}