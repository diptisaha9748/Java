import java.util.Scanner;
public class Triangle{
    public static void main(String[] args) {    
int i, j, k, n;
Scanner sc = new Scanner(System.in);
System.out.print("Enter the no. of elements in the array:");
n = sc.nextInt();
int arr[] = new int[n];
for(i=0; i<n; i++){
    arr[i] = sc.nextInt();
}System.out.print("The elements in the array are:");
 for(i=0; i<n; i++){
    System.out.print(arr[i] + " ");
 } 
 for(i=0; i<n; i++){
    for(j=i+1; j<n; j++){
         for(k=j+1; k<n; k++){
if (arr[i] + arr[j] > arr[k] && arr[j] + arr[k] > arr[i] && arr[k] + arr[i] > arr[j]){
    System.out.println("\nThe triangle can be formed with sides: " +arr[i]+", " +arr[j]+", " +arr[k]);
}
         }
    }
}

}
    }