public class VerticalFlip{
   public static void main(String args[]){
      int arr[][]={{0,9,5},{1,5,3},{3,5,6}};

	// printing before flip
	System.out.println("Before vertical flip : ");
	for(int i=0;i<arr.length;i++){
		  for(int j=0;j<arr[i].length;j++){
	         System.out.print(arr[i][j]+"  ");
		}
		System.out.println();
		}


	int temp[];
	 	 for(int j=0,k=arr.length-1;j<arr.length/2;j++,k--){
		temp=arr[j];
		arr[j]=arr[k];
		arr[k]=temp;
		
     }
	

	System.out.println("After vertical flip : ");

	for(int i=0;i<arr.length;i++){
		  for(int j=0;j<arr[i].length;j++){
	         System.out.print(arr[i][j]+"  ");
		}
		System.out.println();
		}


   }
}