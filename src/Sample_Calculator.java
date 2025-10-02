import java.util.Scanner;
public class Sample_Calculator{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        double num1, num2,result=0;
        char oper;boolean valid=true;
        System.out.println("Enter the num 1:");
        num1 =s.nextDouble();
        System.out.println("Enter the operator (+,-,*,/):");
        oper=s.next().charAt(0);
        System.out.println("Enter the num 2:");
        num2=s.nextDouble();

        switch(oper){
            case'+' ->result=num1+num2;
            case'-'->result=num1-num2;
            case'*'->result=num1*num2;
            case'/'->{
                if (num2==0){
                    System.out.println("You entered 0 it is not possible as a divisor.");
                    valid=false;
                }else{
                    result=num1/num2;
                }
            }
            case'^'->result=Math.pow(num1,num2);
            default -> {
                System.out.println("Invalid operator.");
                valid=false;
            }
        }
        if (valid==true){
            System.out.printf("The result is %.3f",result);
        }
        else{
            System.out.println("Invalid operation");
        }

        s.close();
    }
}