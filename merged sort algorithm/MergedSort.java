class MergedSort{
   public static void main(String args[]){
   int arr[]={5,1,4,2,1,1,3,4,6,7,8};
   print(arr);
   mergedSort(arr,0,arr.length-1);
   print(arr);
    
  }
  
  static void mergedSort(int arr[],int left,int right){
		if(left<right){
		 int mid=(right+left)/2;
		 mergedSort(arr,left,mid);
		 mergedSort(arr,mid+1,right);
		 
		 merge(arr,left,mid,right);
		}
  }
  
  static void print(int arr[]){
      System.out.print("Array elements : ");
      for(int i=0;i<arr.length;i++){
          System.out.print(arr[i]+" ");
      }
  }
  
  
  static void merge(int arr[],int left,int mid,int right){
		int num1=mid-left+1;
		int num2=right-mid;
		int L[]=new int[num1];
		int R[]=new int[num2];
		
		for(int i=0;i<num1;){
		L[i]=arr[left+i++];
		}
		for(int i=0;i<num2;){
		R[i]=arr[mid+1+i++];
		}
        
        int i=0;
        int j=0;
        int k=left;
        while(i!=L.length && j!=R.length){
            if(L[i]<R[j]){
                arr[k++]=L[i++];
            }
            else{
                arr[k++]=R[j++];
            }

        }
        
        while(j!=num2){
            arr[k++]=R[j++];
            
        }
        
        while (i!=num1){
            arr[k++]=L[i++];
        }
        
        
            
  }
}