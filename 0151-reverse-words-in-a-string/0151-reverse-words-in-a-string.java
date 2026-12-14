class Solution {
    public String reverseWords(String s) {
         int count = 0;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb1 = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                if (count != 0) {
                    sb.reverse();
                    boolean flag = false;
                    for (int j = i - 1; j >= 0; j--) {
                        char ch1 = s.charAt(j);
                        if (ch1 != ' ') {
                            flag = true;
                            break;
                        }

                    }
                    if (flag) {
                        sb1.append(sb + " ");
                        sb.delete(0, sb.length());
                    } else {
                        sb1.append(sb);
                        sb.delete(0, sb.length());
                        break;

                    }
                    count = 0;
                    sb.delete(0, sb.length());
                }

            } else {
                count = 1;
                sb.append(ch);
            }
        }
        if (sb.length() > 0) {
            sb.reverse();
            sb1.append(sb);
        }
        return sb1.toString();
    }
}