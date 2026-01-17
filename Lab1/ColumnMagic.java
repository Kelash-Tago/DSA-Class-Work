public class ColumnMagic{
   public static void main(String args[]){
	int arr[][]={{8,2,9},{7,9,3},{2,5,9}};
	int arr2[]=new int[arr[0].length];
	for(int i=0;i<arr.length;i++){
	  for(int j=0;j<arr[i].length;j++){
		arr2[i]=arr2[i]+arr[j][i];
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
	System.out.println("matrix is column magic.");
	else 
	System.out.println("matrix is not column magic.");




   }

}