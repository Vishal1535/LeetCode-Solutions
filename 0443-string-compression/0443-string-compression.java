
class Solution {
    public int compress(char[] ch) {

        if (ch.length == 0) return 0;

        int end = 1, st = 0;
        StringBuilder sb = new StringBuilder();
        int count = 1;

        while (end < ch.length) {

            if (ch[end] == ch[st]) {
                count++;
            } 
            else {
                sb.append(ch[st]);

                if (count > 1)
                    sb.append(count);

                count = 1;
                st = end;
            }

            end++;
        }

        sb.append(ch[st]);

        if (count > 1)
            sb.append(count);

        // Copy compressed string into original array
        for (int i = 0; i < sb.length(); i++) {
            ch[i] = sb.charAt(i);
        }

        return sb.length();
    }
}
