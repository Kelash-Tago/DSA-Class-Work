import java.util.Scanner;
public class reverseSortedArray{
  public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	System.out.print("Enetr the size of array: ");
	int size=sc.nextInt();
	int arr[]=new int[size];
	System.out.print("Enter the array elements : ");
	for(int i=0;i<arr.length;i++){
	arr[i]=sc.nextInt();
	System.out.print("  ");
 }
	int temp=0;
	for(int i=0,k=arr.length-1;i<arr.length/2;i++,k--){
	   	temp=arr[i];
		arr[i]=arr[k];
		arr[k]=temp;
	 }
	System.out.print("Array Elements: ");
	for(int i=0;i<arr.length;i++){
	System.out.print(arr[i]+" ");

		}
	}

}