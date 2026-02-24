import java.util.Scanner;

class program3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double perimeter = sc.nextDouble();

        double side = perimeter / 4;

        System.out.println(side);
        System.out.println(perimeter);
    }
}