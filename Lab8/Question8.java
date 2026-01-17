class Question8{
	public static void main(String args[]){
	    String str="tree";
	    String str2="";
        
	   char arr1[]=str.toCharArray();
	
	int arr2[]=new int[arr1.length];
	for(int i=0;i<arr1.length;i++){
	 for(int j=0;j<arr1.length;j++){
	  if(arr1[i]==arr1[j])
		arr2[i]++; 
		}
	
	 }
	 
	 for(int i=0;i<arr2.length-1;i++){
	     for(int j=0;j<arr2.length-i-1;j++){
	         if(arr2[j]<arr2[j+1]){
	             int tempNum=arr2[j];
	             arr2[j]=arr2[j+1];
	             arr2[j+1]=tempNum;
	             char tempChar=arr1[j];
	             arr1[j]=arr1[j+1];
	             arr1[j+1]=tempChar;
	         }
	     }
	     
	 }
	 
	 for(int i=0;i<arr1.length;i++){
	     System.out.print(arr1[i]+"="+arr2[i]+" ,");
	     str2=str2+arr1[i];
	 }
     System.out.println();
	 System.out.println("first string : "+str);
	 System.out.println("Updated string : "+str2);

	
		
   }

}