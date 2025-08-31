import java.util.Scanner;
public class Array_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        // taking input of the array elements
        System.out.print("Enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        //printing the array elements
        System.out.print("Array elements are: ");
            for (int i = 0; i < n; i++) {     
                System.out.print(arr[i] + " ");
            sum += arr[i];
            }   
            //printing sum of array elements
       System.out.print("\nSum of the array elements: " + sum);      
    }
}