class MergeTwoSortedArray{
    public static void main(String args[]){
    
     int arr1[]={1,4,4};
     int arr2[]={2,3,6,7};
     int merged[]=new int[arr1.length+arr2.length];  
     boolean array1[]=new boolean[arr1.length] ;
     boolean array2[]=new boolean[arr2.length];
     int k=0;
     for(int i=0;i<arr1.length;i++){

        for(int j=0;j<arr2.length;j++){
            if(arr1[i]>arr2[j] && array2[j]==false){
                merged[k++]=arr2[j];
                array2[j]=true;
            }

            else {
                merged[k++]=arr1[i];
                array1[i]=true;
                break;
            }

        }

     }
     for(int i=0;i<arr2.length;i++){
        if(array2[i]==false){
            merged[k++]=arr2[i];
            array2[i]=true;

        }

     }

     for(int i=0;i<merged.length;i++){
        System.out.println(merged[i]);
     }

    }
}