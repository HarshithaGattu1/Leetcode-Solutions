class Solution {
    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();

        for(char ch : s.toCharArray()) {
            if(res.length() > 0) {
                char prev = res.charAt(res.length()-1);
                if(Math.abs(prev - ch) == 1 || Math.abs(prev - ch) == 25) {
                    res.deleteCharAt(res.length()-1);
                    continue;
                }
            }

            res.append(ch);
         
        }

        return res.toString();
    }
}