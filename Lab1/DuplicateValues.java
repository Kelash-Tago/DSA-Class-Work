import java.util.Scanner;
public class DuplicateValues{
   public static void main(String args[] ){
   Scanner sc= new Scanner(System.in);
	System.out.print("Enetr array1 size: ");
	int size1=sc.nextInt();
	int arr1[]=new int[size1];
	int duplicateValues=0;
	boolean arr2[]=new boolean[size1];

	System.out.print("Enetr array1 elements : ");
	for(int i=0;i<arr1.length;i++){
	arr1[i]=sc.nextInt();
	
        }
	
	for(int i=0;i<arr1.length;i++){
		for(int j=0;j<arr1.length;j++)
		if(arr2[j]==false && arr1[i]==arr1[j] && i!=j ){
			arr2[i]=true;
			duplicateValues++;
		
             }	 	  
       }


     System.out.println("Duplicate values "+duplicateValues);
	}

  }