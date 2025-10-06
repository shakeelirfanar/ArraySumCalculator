import java.util.Scanner;
public class ArraySumCalculator{
    static Scanner s=new Scanner(System.in);
    public static void main(String[] args){
        int n;
        System.out.println("Enter a size of an array:");
        n=s.nextInt();s.nextLine();
        System.out.println("Enter the data type of an array:");
        String type=s.nextLine(). toLowerCase();
        System.out.println("Enter the elements of an array:");
        switch(type) {
            case "int":
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = s.nextInt();
                    s.nextLine();
                }

                if (isyes()) System.out.println("The sum is:" + sum(arr));
                break;


            case "float":
                float[] arr2 = new float[n];
                for (int i = 0; i < n; i++) {
                    arr2[i] = s.nextFloat();
                    s.nextLine();
                }
                if (isyes()) System.out.println("The sum is :" + sum(arr2));
                break;


            case "double":
                double[] arr3 = new double[n];
                for (int i = 0; i < n; i++) {
                    arr3[i] = s.nextDouble();
                }
                if (isyes()) System.out.println("The sum is :" + sum(arr3));
                break;

            case "string":
                String[] arr4 = new String[n];
                for (int i = 0; i < n; i++) {
                    arr4[i] = s.nextLine();
                }
                if (isyes()) System.out.println("The sum is :" + sum(arr4));
                break;
            default:
                System.out.println("Invalid type entered.");break;
        }
    }
    static boolean isyes(){
        System.out.println("Enter YES if you want the addition of these elements:");
        String res=s.nextLine().trim().toLowerCase();
        return res.equals("yes");
    }

     static int sum(int ... numbers){
        int sum=0;
        for (int number:numbers){
            sum+=number;
        }return sum;
    }
    static float sum(float ... numbers){
        float sum=0;
        for (float number:numbers){
            sum+=number;
            }return sum;}
    static double sum(double ... numbers){
        double sum=0;
        for (double number:numbers){
            sum+=number;
        }return sum;}
    static String sum(String ... numbers){
        StringBuilder sum= new StringBuilder();
        for (String number:numbers){
            sum.append(number).append(" ");
        }return sum.toString().trim();}


}