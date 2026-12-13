
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        sb.append(s.charAt(0));

        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                char last = sb.charAt(sb.length() - 1);
                sb.append((char)(last + (ch - '0')));
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
