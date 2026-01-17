
class Main {
    public static void main(String[] args) {
        int arr1[]={1,4,4,3,2};
        print(arr1);
        SelectionSort(arr1);
        print(arr1);
        
        System.out.println();
        System.out.println();

        
        int arr2[]={1,4,4,3,2};
        print(arr2);

        bubbleSort(arr2);
        print(arr2);
        
          
        System.out.println();
        System.out.println();

        
         int arr3[]={1,2,4,3,4};
        print(arr3);

        insertionSort(arr3);
        print(arr3);
        
        System.out.println("");
    }
    
    static void SelectionSort(int arr[]){
        int min=0;
        int count =0;
        boolean sorted=true;
        for(int i=0;i<arr.length;i++){
         min=i;
         for(int j=1+i;j<arr.length;j++){
             count++;
           if(arr[j]<arr[min]){
               min=j;
               sorted=false;
           }  // if closed
         }// inner loop closed
         int temp=arr[i];
         arr[i]=arr[min];
         arr[min]=temp;
        }// outer loop closed
        
        System.out.println("sorted successfully selection sort with total iterations: "+count);
    }// fuction closed 
    
    
    static void bubbleSort(int arr[]){
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                count++;
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("sorted successfully using bubble sort with iteration : "+count);
    }
    
    
   static void insertionSort(int arr[]){
        int count =0;
        for(int i =1;i<arr.length;i++){
            int num=arr[i];
            int j=i-1;
            for(;j>=0;j--){
                count++;
                if(num<arr[j])
                    arr[j+1]=arr[j];
                else break;
                
            }
            arr[j+1]=num;
        }
        System.out.println("sorted using insertion sort with total iteration : "+count);
    }
    
    
    
    static void print(int arr[]){
        System.out.print("Array elements :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
  
}// class 