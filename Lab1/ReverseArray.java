import java.util.Scanner;
 class ReverseArray{
  public static void main(String args[] ){
   Scanner sc=new Scanner(System.in);
	System.out.print("Enetr array size: ");
	int size=sc.nextInt();
	int arr1[]=new int[size];
	int arr2[]=new int[size];
	System.out.print("Enetr array elements : ");
	for(int i=0;i<arr1.length;i++){
	arr1[i]=sc.nextInt();
	
    }
	for(int i=0,k=arr1.length-1;i<arr1.length;i++,k--){
	arr2[i]=arr1[k];
	
	}
	
	System.out.print("Array 1 :");
	for(int i=0;i<arr1.length;i++){
	System.out.print(arr1[i]+" ");
    }
   System.out.println();
  System.out.print("Array 2 :");
	for(int i=0;i<arr2.length;i++){
	System.out.print(arr2[i]+" ");
    }

}

}