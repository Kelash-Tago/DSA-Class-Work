class FrequencyOfNumbers{
	public static void main(String args[]){
	int arr1[]={-09,9,9,-9,-9,09,09};
	
	int arr2[]=new int[arr1.length];
	for(int i=0;i<arr1.length;i++){
	 for(int j=0;j<arr1.length;j++){
	  if(arr1[i]==arr1[j])
		arr2[i]++; 
		}
	
	 }


	System.out.print("Array values are :");
	for(int i=0;i<arr1.length;i++){
	System.out.print(arr1[i]+" " );
	}

	System.out.println();

	boolean isPrinted=false;
	for(int i=0;i<arr1.length;i++){
	isPrinted=false;
	for(int j=0;j<i;j++){
		if(arr1[i]==arr1[j])
		isPrinted=true;
		}

	if(!isPrinted)
	System.out.println(arr1[i]+" occurs "+arr2[i]+" times.");
		
	}
		
   }

}