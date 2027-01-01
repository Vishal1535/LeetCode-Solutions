class Solution {
    Map<String, Integer> dp = new HashMap<>();

    public int minStickers(String[] stickers, String target) {
        int[][] count = new int[stickers.length][26];

        for (int i = 0; i < stickers.length; i++) {
            for (char c : stickers[i].toCharArray()) {
                count[i][c - 'a']++;
            }
        }

        dp.put("", 0);

        return solve(count, target);
    }

    private int solve(int[][] stickers, String target) {
        if (dp.containsKey(target)) {
            return dp.get(target);
        }

        int[] need = new int[26];

        for (char c : target.toCharArray()) {
            need[c - 'a']++;
        }

        int ans = Integer.MAX_VALUE;

        for (int[] sticker : stickers) {
            if (sticker[target.charAt(0) - 'a'] == 0) {
                continue;
            }

            StringBuilder remaining = new StringBuilder();

            for (int i = 0; i < 26; i++) {
                int diff = need[i] - sticker[i];

                for (int j = 0; j < diff; j++) {
                    remaining.append((char) ('a' + i));
                }
            }

            int next = solve(stickers, remaining.toString());

            if (next != -1) {
                ans = Math.min(ans, next + 1);
            }
        }

        int result = ans == Integer.MAX_VALUE ? -1 : ans;

        dp.put(target, result);

        return result;
    }
}