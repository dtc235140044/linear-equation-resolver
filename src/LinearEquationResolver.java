import java.util.Scanner;

public class LinearEquationResolver {
    public static void main(String[] argz){

        System.out.println("Linear Equation Resolver");
        System.out.println("Given a equation as 'a * x + b  = c', please enter the constants: ");

        Scanner a = new Scanner(System.in);


        System.out.print("x:  ");
        double x = a.nextDouble();

        System.out.print("y:  ");
        double y = a.nextDouble();

        System.out.print("z:  ");
        double z = a.nextDouble();


        if (x != 0) {

            double answer = (z - y) / x;


        System.out.printf("Equation passes with o = %f\n", answer);

        }
        else {
            if( y == z )
            {
                System.out.print("The solution is all x!");

            }
            else
            {
                System.out.print("The solution is not all x!");
            }
        }


    }


}
