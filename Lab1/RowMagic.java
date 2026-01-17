public class RowMagic{
   public static void main(String args[]){
	int arr[][]={{7,7,8},{8,3,5},{9,9,9}};
	int arr2[]=new int[arr.length];
	for(int i=0;i<arr.length;i++){
	  for(int j=0;j<arr[i].length;j++){
		arr2[i]=arr2[i]+arr[i][j];
	  }
	}
	boolean isEqual=true;
	for(int j=0;j<1;j++){
	  for(int k=0;k<arr.length;k++){
		if(arr2[j]!=arr2[k]){
		isEqual=false;
		}
	}
	}


		// printing array values
		for(int i=0;i<arr.length;i++){
		  for(int j=0;j<arr[i].length;j++){
	         System.out.print(arr[i][j]+"  ");
		}
		System.out.println();
		}



    
	if(isEqual)
	System.out.println("matrix is row magic.");
	else 
	System.out.println("matrix is not row magic.");




   }

}