class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> map = new HashMap<>();
        int l = 0;
        int count = s1.length();
        for (char c : s1.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int r = 0; r < s2.length(); r++) {
            char c = s2.charAt(r);
            if (map.containsKey(c)) {
                if (map.get(c) > 0) {
                    count--;
                }
                map.put(c, map.get(c) - 1);
            }
            if (r - l + 1 > s1.length()) {
                char lc = s2.charAt(l);
                if (map.containsKey(lc)) {
                    if (map.get(lc) >= 0) {
                        count++;
                    }
                    map.put(lc, map.get(lc) + 1);
                }
                l++;
            }
            if (count == 0) {
                return true;
            }

        }
        return false;
    }
}