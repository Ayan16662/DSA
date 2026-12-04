class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;

        while (read < chars.length) {
            char ch = chars[read];
            int count = 0;

            while (read < chars.length && chars[read] == ch) {
                read++;
                count++;
            }

            chars[write++] = ch;

            if (count > 1) {
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write;
    }
}