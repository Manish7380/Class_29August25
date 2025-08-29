import java.util.Scanner;
public class PrintAllOddNum {
    public static void main(String[] args) {
        System.out.println("Program to find odd number from 1 to n");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of num to find the odd number from 1 to num: ");
        int num = input.nextInt();

        for(int i =0; i<= num; i++){
            if(i%2 != 0 ){
                System.out.println(i);

            }

        }
    }
}
