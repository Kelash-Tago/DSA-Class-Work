public class HorizontalFlip{
   public static void main(String args[]){
      int arr[][]={{8,2,9},{7,9,3},{2,5,9}};

	// printing before flip
	System.out.println("Before horizontal flip : ");
	for(int i=0;i<arr.length;i++){
		  for(int j=0;j<arr[i].length;j++){
	         System.out.print(arr[i][j]+"  ");
		}
		System.out.println();
		}


	int temp=0;
	for(int i=0;i<arr.length;i++){
 	 for(int j=0,k=arr[i].length-1;j<arr[i].length/2;j++,k--){
		temp=arr[i][j];
		arr[i][j]=arr[i][k];
		arr[i][k]=temp;
		
     }
	}

	System.out.println("After horizontal flip : ");

	for(int i=0;i<arr.length;i++){
		  for(int j=0;j<arr[i].length;j++){
	         System.out.print(arr[i][j]+"  ");
		}
		System.out.println();
		}


   }
}