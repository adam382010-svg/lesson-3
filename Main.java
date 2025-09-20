import java.util.Scanner;
public class Main {
    public static void main(String[] args) { 
        Scanner scn1 = new Scanner(System.in); 
        String str = scn1.nextLine();
        System.out.println("The String is "+str);
        int num= scn1.nextInt();
        System.out.println("Number is "+num);
        float fnum = scn1.nextFloat();
        System.out.println("The floating num is "+fnum);
    }
}