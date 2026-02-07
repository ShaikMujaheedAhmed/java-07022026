import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the lenth of rectangle : ");
        int length = sc.nextInt();
        System.out.print("Enter the width of rectangle : ");
        int width = sc.nextInt();

        System.out.print("Enter the side of rectangle : ");
        int side = sc.nextInt();

        Rectangle rectangle = new Rectangle(length, width);
        System.out.println("The area of rectangle : "+rectangle.area());
        System.out.println("the perimeter of rectangle is : "+rectangle.perimeter());

        Square square = new Square(side);
        System.out.println("The are od Square is : "+square.area());
        System.out.println("The perimeter of square is : "+square.perimeter());

    }
}
