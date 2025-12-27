import java.util.Scanner;
public class Euclid {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("int a: ");
        int a = input.nextInt();
        System.out.print("int b: ");
        int b = input.nextInt();
        int c = gcd(a, b);
        System.out.printf("GCD of a and b is %d", c);
        if(c == 1){
            System.out.println("a and b are realtively prime!");
        }
    }

    public static int gcd(int a, int b){
        if(b == 0) return a;
        return gcd(b, (a%b));
    }
}
