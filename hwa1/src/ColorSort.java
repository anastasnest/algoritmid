/** Sorting of balls.
 * @since 1.8
 */
public class ColorSort {

   enum Color {red, green, color, blue};
   
   public static void main (String[] param) {
      // for debugging
   }
   
   public static void reorder (Color[] balls) {
       int redBalls = 0;
       int greenBalls = 0;
       int blueBalls = 0;
       for (Color color : balls) {
           if (color == Color.red) {
               redBalls++;
           } else if (color == Color.green) {
               greenBalls++;
           } else if (color == Color.blue) {
               blueBalls++;
           }
       }

       filling(0, redBalls, balls, Color.red);

       int redAndGreenBalls = redBalls + greenBalls;

       filling(redBalls, redAndGreenBalls, balls, Color.green);

       filling(redAndGreenBalls, redBalls + greenBalls + blueBalls, balls, Color.blue);

   }

   private static void filling (int startPoint, int numberOfBalls, Color[] balls, Color color) {
       for (int i = startPoint; i < numberOfBalls; i++) {
           balls[i] = color;
       }
   }
}

