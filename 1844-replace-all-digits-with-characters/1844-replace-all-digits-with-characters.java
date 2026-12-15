class Solution {
    public String replaceDigits(String s) {
        StringBuilder m= new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            char ch = s.charAt(i);
            m.append(ch);
            if(i+1<s.length()){
            int digit = s.charAt(i+1)-'0';

            char newChar = (char)(ch + digit); 
            m.append(newChar);
        }
        }
         return m.toString();
    }
}