class Solution {
    public String reversePrefix(String word, char ch) {
        int j = 0;

        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            if(c == ch) {
                int k = i;

                while(j < k) {
                    word = swap(word, j++, k--);
                }
                break;
            }
        }

        return word;
    }

    public static String swap(String str, int i, int j) {
        char[] chars = str.toCharArray();

        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;

        return new String(chars);
    }
}