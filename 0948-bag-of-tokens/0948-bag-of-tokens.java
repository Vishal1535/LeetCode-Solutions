class Solution {
    public int bagOfTokensScore(int[] arr, int power) {
         Arrays.sort(arr);
        int score = 0, st = 0, end = arr.length - 1;
        while (st <= end) {
            if (power >= arr[st]) {
                score++;
                power -= arr[st];
                st++;
            } else {
                if (score >= 1 && st != end) {
                    score--;
                    power += arr[end];
                    end--;
                } else
                    break;
            }
        }
        return score;
    }
}