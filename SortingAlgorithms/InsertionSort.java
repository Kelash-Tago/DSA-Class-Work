class InsertionSort{
	public static void main(String args[]){
		int arr[]={1,6,3};
		print(arr);
		for(int i=1;i<arr.length;i++){
			int num=arr[i];
			int j= i-1;
			while(j>=0){
				if(num<arr[j]){
					arr[j+1]=arr[j];
					j--;
				}
				else break;
				
			}
			arr[j+1]=num;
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