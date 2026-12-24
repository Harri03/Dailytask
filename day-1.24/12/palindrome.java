import java.util.*;
class palindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number:");//121
        int n=sc.nextInt();
        int rev=0;
        int temp=n;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;
        }

        if(temp==rev){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }
    }
}