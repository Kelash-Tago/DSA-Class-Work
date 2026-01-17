class Question7{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,7,5,9};
      for(int i=0;i<arr.length;i++){
         if(i%2==0){
            
          for(int j=i;j<arr.length;j++){
             if(arr[j]%2==0){
                 int temp=arr[i];
                 arr[i]=arr[j];
                 arr[j]=temp;
                
                 break;
             }// inner if block
          }// inner for loop
         } // outer if block
        else if(i%2!=0){
          for(int j=i;j<arr.length;j++){
             if(arr[j]%2!=0){
                 int temp=arr[i];
                 arr[i]=arr[j];
                 arr[j]=temp;
                
                 break;
             }// inner if block
          }// inner for loop
        }
     
    }// outer for loop 
    
    
    // print
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    
   }//main function
}