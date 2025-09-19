import org.code.neighborhood.*;
public class ShakePainter extends PainterPlus {
  /*
  The purpose of the "cup" method is to paint the shake to go along with the burger. First, the paint is set to the required
  amount (12). Then, a simple while loop that repeates twice is used that checks that the painter still has paint then executes 
  code that moves the painter in a zig-zag pattern to paint the shake.
  */
  public void cup() {
    // Set the required amount of paint.
    setPaint(12);
    // Checking for paint.
    while(hasPaint()) {
    // Paint the first line.
    paint("#fdf0d2");
    move();
    paint("#fdf0d2");
    move();
    paint("#fdf0d2");
    // Move upwards and turn left.
    turnLeft();
    move();
    turnLeft();
    // Paint the next line.
    paint("#fdf0d2");
    move();
    paint("#fdf0d2");
    move();
    paint("#fdf0d2");
    // Move up and turn right.
    turnRight();
    move();
    turnRight();
    // The loop is repeated again to finish painting the shake.
    }
  }
  /*
  The purpose of the "straw" method is to paint the straw for the shake. The paint is set to the required amount (2), then an if
  statement checks that the painter has paint. If true, the painter moves into position to paint the straw and then does so.
  If false, the statement "They forgot the straw!" is printed into the console (this shouldn't happen since the right ammount
  of paint is set at the start of the method but I just added it for fun).
  */
  public void straw() {
    // Set the right amount of paint.
    setPaint(2);
    // Check that the painter has paint.
    if(hasPaint()) {
    // Move into position.
    move();
    turnLeft();
    // Paint the straw.
    paint("red");
    move();
    paint("red");
    // If the painter does not have paint, the console prints that "They forgot the straw!".
    } else {
    System.out.print("They forgot the straw!");
    }
  }
  /*
  The purpose of the "paintShake" method is to cleanly paint the shake in the NeighborhoodRunner.java section similarly to the
  "paintBurger" method contained in the BurgerPainter class. This is done by calling the two methods.
  */
  public void paintShake() {
    // Call the methods needed to paint the shake by only using one method.
    cup();
    straw();
  }
}