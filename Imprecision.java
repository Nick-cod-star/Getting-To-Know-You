
/**
 * Illustrates floating point imprecision when using large numbers
 * or very small numbers
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 02/10/2026
 */
public class Imprecision
{
    public static void main(String [] args) {   
        double x = 12345.6789e200;
        double y,z;
        y=1/x;
        z=x*y;     
        
        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z is: " + z);
        System.out.println("The value of 1-z is: " +
                            "this adds more to the print" + (1-z));
    }
}