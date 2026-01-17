import java.util.Scanner;
class Fibonacci
{
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter number for fibonacci series upto that number : ");
        int num=obj.nextInt();
        for(int i=0;i<=num;i++){
            System.out.print(factorial(i)+" ");
        }
    }
     public static int fibonacci(int n ){
         if(n==1 || n==0){
             return n;
         }
         
         return fibonacci(n-1)+fibonacci(n-2);
     }
     
}
     
     