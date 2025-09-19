import org.code.neighborhood.*;
public class BurgerPainter extends PainterPlus {
  /*
  The purpose of the "topBun" method is to paint the top bun of the burger. The method paints the top of the bun
  by  first setting the required amount of paint (3) then using a while loop to check for paint which also contains a
  if statement that makes sure the painter is facing the correct direction. If these conditions are true, then the painter
  moves and paints the bun. The painter then moves down to paint the rest of the top bun, setting the needed paint again,
  and using the same while loop and if statement configuration to paint the rest of the bun.
  */
  public void topBun() {
    // Set the needed amount of paint.
    setPaint(3);
    // Check for paint to let the painter know when to stop.
    while(hasPaint()) {
    // Makes sure that the painter is facing the right direction.
    if(isFacingEast()) {
    // Paints the top of the top bun.
    move();
    paint("#b5651d");
    }
    }
    // Moving into position to paint the rest of the top bun.
    move();
    move();
    turnRight();
    move();
    turnRight();
    // Setting needed paint.
    setPaint(5);
    // Checking for paint again.
    while(hasPaint()) {
    // Checking direction again.
    if(isFacingWest()) {
    // Paints the rest of the bun.
      move();
      paint("#b5651d");
    }
    }
  }
  /*
  The purpose of the "fillings" method is to paint the fillngs of the burger which consists of lettuce, cheese, and a beef patty.
  The method sets the amount of paint needed for each layer (5), and then uses a while loop to paint the layer, checking
  if the painter still has paint. The loop also contains an if statement to ensure that the painter is facing the correct direction.
  */
  public void fillings() {
    // Gets the painter into position.
    turnLeft();
    move();
    turnLeft();
    // Gives the painter the needed paint to paint the layer.
    setPaint(5);
    // Checks if the painter has paint, if they do then the if statement and code below it are executed.
    while(hasPaint()) {
    // Makes sure the painter is facing the right direction.
    if(isFacingEast()) {
    // Paints the filling layer.
      paint("#c2d591");
      move();
    }
    }
    // Essentially does the same thing as the previous chunk of code, now getting into postion and setting paint.
    turnRight();
    move();
    turnRight();
    setPaint(5);
    // Checking for paint again.
    while(hasPaint()) {
    // Checking direction again.
    if(isFacingWest()) {
    // Paints the layer.
      move();
      paint("#ffd766");
    }
    }
    // Getting into positon, setting needed paint.
    turnLeft();
    move();
    turnLeft();
    setPaint(5);
    // Check for paint.
    while(hasPaint()) {
    // Check direction.
    if(isFacingEast()) {
    // Paint the layer.
      paint("#792b1c");
      move();
    }
    }
  }
  /*
  The purpose of the "bottomBun" method is to paint the bottom bun of the burger. The method moves the painter into position,
  sets the required amount of paint (5), then uses a while loop that checks for paint that again contains an if statement
  to check that the painter is facing the correct direction. If both of these conditions are met, the bottom bun is painted
  and the painter stops when there is no paint left.
  */
  public void bottomBun() {
    // Getting into position.
    turnRight();
    move();
    turnRight();
    // Setting required paint.
    setPaint(5);
    // Checking for paint.
    while(hasPaint()) {
    // Checking for direction
    if(isFacingWest()) {
    // Paints the bottom bun.
      move();
      paint("#b5651d");
    }
    }
  }
  /*
  The purpose of the final method contained in the BurgerPainter class, "paintBurger", is to put the three methods together in order
  to cleanly paint the burger in the NeighborhoodRunner.java section. It does this by calling the three methods.
  */
  public void paintBurger() {
    // Call all of the methods to paint the burger by using only one method.
    topBun();
    fillings();
    bottomBun();
  }
}