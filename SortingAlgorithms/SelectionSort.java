class SelectionSort{
	public static void main(String args[]){
		int arr[]={1,3,7,4,9,5,6};
		print(arr);
		
		for(int i=0;i<arr.length;i++){
			int k=i;
			for(int j=i+1;j<arr.length;j++){
				if(arr[k]>arr[j])
					k=j;
			}
			int temp=arr[i];
			arr[i]=arr[k];
			arr[k]=temp;
		
		}
		print(arr);
		
	}	
	 static void print(int arr[]){
		 System.out.println("Array elements:" );
		 for(int i=0;i<arr.length;i++){
			 System.out.print(arr[i]+" ");
		 }
		 
	 }
}