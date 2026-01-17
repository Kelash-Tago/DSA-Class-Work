class Question5{
    public static void main(String args[]){
        String str="am2 I1 boy4 a3";
        System.out.println("String : "+str);
        
        
       String[] arr = str.split(" ");
     for(int i=0;i<arr.length;i++){
         char character1=arr[i].charAt(arr[i].length()-1);
         int num1=Character.getNumericValue(character1);
         String temp=arr[num1-1];
         arr[num1-1]=arr[i];
         arr[i]=temp;
    
       }
     
     String str2="";
     
      for (int i=0;i<arr.length;i++){
          arr[i]=arr[i].substring(0, arr[i].length() - 1);
         str2=str2+arr[i]+" ";
      }
      
      System.out.println("before sorting : "+str); 
      System.out.println("After sorting : "+str2);

           

      
    }
}