
/**
 * Write a description of class jjgg here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class jjgg
{
     public static void main(String[] args)
    {
    int[] numbers = {10, 20, 30, 40, 50};
    double sum = 0;
    for (int i = 0; i < numbers.length; i++) {
      sum += numbers[i];
    }
    double average = sum / numbers.length;
    System.out.println("The average of the numbers in the array is: " + average);
    }
}