class RemoveDuplicate{
	public static void main(String args[]){
	int arr[]={0, 0, 17, 0, 17, 15, 15, 17, 0, 6};	
	int repeatedNum=0;
	boolean arr2[]=new boolean[arr.length];
	for(int i=0;i<arr.length;i++){ 
		for(int j=i+1;j<arr.length;j++){
		if(arr[i]==arr[j]){
		arr2[j]=true;
		}
		
	   }
	}
	for(int i=0;i<arr2.length;i++){
	if(arr2[i]==true)
	repeatedNum++;
	}
	int arr3[]=new int[arr.length-repeatedNum];
	int k=0;
	for(int i=0;i<arr.length;i++){
	if(arr2[i]==false){
	arr3[k++]=arr[i];
		}
	}
	System.out.println();
	System.out.print("Original array:");
	for(int i=0;i<arr.length;i++){
	System.out.print(arr[i]+" ");
    }
	System.out.println();

	System.out.print("After Removing  array:");

	for(int i=0;i<arr3.length;i++){
	System.out.print(arr3[i]+" ");
		}
	System.out.println();
	System.out.println("Original array size: "+arr.length);
	
	System.out.println("Array size after removing duplicate: "+(arr.length-repeatedNum));


   }
}