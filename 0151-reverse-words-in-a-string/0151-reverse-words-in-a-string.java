
class Solution {
    public String reverseWords(String s) {
        String str = "";
        int n = s.length() - 1;

        while(n >= 0) {

            if(s.charAt(n) == ' ') {
                n--;
                continue;
            }

            int j = n;

            while(n >= 0 && s.charAt(n) != ' ') {
                n--;
            }

            str += s.substring(n + 1, j + 1);
            str += " ";
        }

        return str.trim();
    }
}
