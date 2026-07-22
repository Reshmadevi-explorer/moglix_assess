import java.util.*;

public class Main{
    
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        System.out.println(longestValidParenthesis(str));
        sc.close();

    }

    static int longestValidParenthesis(String str){

        Stack <Integer> stack=new Stack <>();
        stack.push(-1); //initial boundary
        int maxLen=0;

        for(int i=0;i<str.length();i++){

            char ch=str.charAt(i);
            if(ch=='('){
                stack.push(i);
            }
            else{

                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i); //unmatched ')' becomes a new boundary
                }
                else{

                    maxLen=Math.max(maxLen,i-stack.peek()); 
                }
            }
        }
        return maxLen;
    }
}