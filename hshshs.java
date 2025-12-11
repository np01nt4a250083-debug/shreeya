
/**
 * Write a description of class hshshs here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class hshshs
{
     public static void main(String[] args) {
    int[] array1D = {1, 2, 3, 4, 5};
    int[][] array2D = {
      {1, 2, 3},
      {4, 5, 6},
      {7, 8, 9}
    };
    System.out.println("Elements of 1D Array:");
    for (int i = 0; i < array1D.length; i++) {
      System.out.print(array1D[i] + " ");
    }
    System.out.println("\nElements of 2D Array:");
    for (int i = 0; i < array2D.length; i++) {
      for (int j = 0; j < array2D[i].length; j++) {
        System.out.print(array2D[i][j] + " ");
      }
      System.out.println();
    }
  }
}