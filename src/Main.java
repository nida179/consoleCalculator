import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("ENTER THE NUMBER: ");
        double n1 = sc.nextDouble();
        System.out.print("ENTER THE NUMBER 2: ");
        double n2 = sc.nextDouble();
        double result = 0;
        System.out.print("ENTER THE OPERATOR WHICH YOU WANT TO PERFORM ON TWO NUMBERS: ");
        char op = sc.next().charAt(0);

        switch(op){
            case '+':
                System.out.print("THE SUM OF TWO NUMS IS: " +(n1+n2));
                break;
            case '-':
                System.out.print("THE DIFFERENCE OF TWO NUMS IS: "+(n1-n2));
                break;
            case '*':
                System.out.print("THE MULTIPLE OF TWO NUMS IS: " + (n1*n2));
                break;
            case '/':
                if(n2==0){
                    System.out.println("DIVIDER CANNOT BE ZERO");
                    System.out.print("ENTER n2 AGAIN: ");
                    n2 = sc.nextDouble();
                }
                else {
                    System.out.print("THE DIVISION OF TWO NUMS IS: " + (n1 / n2));
                    break;
                }
            case '%' :
                System.out.print("THE MODULUS OF TWO NUMS IS: "+(n1%n2));
                break;
            default:
                System.out.print("INVALID STATEMENT");
        }


    }
}