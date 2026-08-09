import java.util.Scanner;
public class main{
    public static void main(String args[]){
        
        System.out.print("MENU");
        System.out.print("1.ADD");
        System.out.print("2.MULT");
        System.out.print("3.SUBT");
        int choice,a,b;
        System.out.print("Enter choice: ");
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        choice=sc.nextInt();
        switch(choice){
            case 1:System.out.print("Answer is: " +(a+b));
                    break;
            
            
            case 2:System.out.println("Answer is: " +(a*b));
                    break;
        }

    }
}