class Solution {
    public int compress(char[] chars) {

        int n = chars.length;
        int index = 0;

        for(int i = 0; i < n; i++) {

            char ch = chars[i];
            int count = 1;

            while(i + 1 < n && chars[i] == chars[i + 1]) {
                count++;
                i++;
            }

            
            chars[index] = ch;
            index++;

          
            if(count > 1) {

                String s = String.valueOf(count);

                for(int j = 0; j < s.length(); j++) {
                    chars[index] = s.charAt(j);
                    index++;
                }
            }
        }

        return index;
    }
}