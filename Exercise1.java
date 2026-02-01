import java.util.Scanner;
public class Exercise1{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the maths marks");
        double maths = sc.nextDouble();
        System.out.println("Enter the Physics marks");
        double physics = sc.nextDouble();
        System.out.println("Enter the biology marks");
        double biology = sc.nextDouble();
        System.out.println("Enter the social marks");
        double social = sc.nextDouble();
        System.out.println("Enter the english marks");
        double english = sc.nextDouble();
        System.out.println("Enter the hindi marks");
        double hindi = sc.nextDouble();
        double total = (maths+physics+biology+social+english+hindi);
        double p =(total/600);
        double percentage =p*100;
        System.out.println("Percentage"+percentage+"%");
    }
}