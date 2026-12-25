import java.util.Stack;
public class ReverseString {//using java collection framework

    public static String reverseString(String str){
        Stack<Character> s= new Stack<>();
        int idx = 0;
        while(idx< str.length()){
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);
        }
        //str = result.toString(); ya iskrei jgha upar return type de dege string
        return result.toString();

    }
    
        public static void main(String[] args) {
            String str = "HElloWorld!";
            String result = reverseString(str);
            System.out.println(result);
      
        }
    }

