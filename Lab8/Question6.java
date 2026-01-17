
class Question6{
    public static void main(String[] args) {
        int arr[]={1,0,0,2,2,0,1,2};
        for(int i=0;i<arr.length;i++){
           int min=i;
           for(int j=i+1;j<arr.length;j++){
               if(arr[j]<arr[min]){
                   min=j;
               }
           }
           int temp=arr[i];
           arr[i]=arr[min];
           arr[min]=temp;
        }
        
         System.out.println("Colors in sorted order : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
      
    }
}