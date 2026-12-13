class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(i % 2 == 1) {
                char ch = s.charAt(i-1);
                res.append((char)(ch+s.charAt(i)-'0'));
            }
            else {
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }
}