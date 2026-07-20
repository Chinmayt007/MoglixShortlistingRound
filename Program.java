import java.util.*;

public class Program{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(solve(str));
        sc.close();
    }

    public static int solve(String s) {
        int open=0, close=0, max=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='(')
                open++;
            else
                close++;
            if(open==close)
                max=Math.max(max, open*2);
            else if(close>=open)
                open=close=0;
        }
        open=close=0;
        for(int i=s.length()-1; i>=0; i--){
            if(s.charAt(i)=='(')
                open++;
            else
                close++;
            if(open==close)
                max=Math.max(max, open*2);
            else if(close<=open)
                open=close=0;
        }
        return max;
    }
}