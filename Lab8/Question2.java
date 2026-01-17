
class Question2 {
    public static void main(String[] args) {
        int arr1[]={1,3,4,5};
        int arr2[]={2,4,6,};
        int[] arr3=mergedSortedArray(arr1,arr2);
        print(arr3);
        
        System.out.println();
        System.out.println();
    
        
    
    }
   
    
    
    static void print(int arr[]){
        System.out.print("Array elements :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
  
  static int[] mergedSortedArray(int arr1[],int arr2[]){
      int arr3[]=new int[arr1.length+arr2.length];
      int i=0,j=0,k=0;
      while(i<arr1.length && j<arr2.length){
          if(arr1[i]<arr2[j])
          arr3[k++]=arr1[i++];
          else 
          arr3[k++]=arr2[j++];
      }
      while(j!=arr2.length){
          arr3[k++]=arr2[j++];
      }
      
      while(i!=arr1.length){
          arr3[k++]=arr1[i++];
      }
     
     return arr3; 
  }
  
  
}// class 