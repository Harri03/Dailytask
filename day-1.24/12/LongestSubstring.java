import java.util.Scanner;

public class LongestSubstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a String :");//abcabcbb
        String s=sc.nextLine();

        int max=0;

        for(int i=0;i<s.length();i++){
            String ans="";

            for(int j=i;j<s.length();j++){
                char ch=s.charAt(j);
                if(ans.indexOf(ch)!=-1){
                    break;
                }
                ans+=ch;
                if(ans.length()>max){
                    max=ans.length();
                }
            }
        }
        System.out.println(max);
    }
}
