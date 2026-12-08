class Solution {
    public int balancedString(String s) {
        int n = s.length();
        int size = n / 4;
        HashMap<Character, Integer> mp = new HashMap<>();
        mp.put('Q', 0);
        mp.put('W', 0);
        mp.put('E', 0);
        mp.put('R', 0);
        for (char c : s.toCharArray()) {
            mp.put(c, mp.get(c) + 1);
        }
        
        if (mp.get('Q') == size &&
            mp.get('W') == size &&
            mp.get('E') == size &&
            mp.get('R') == size) {
            return 0;
        }
        
        int l = 0;
        int ans = n;
        for (int r = 0; r < n; r++) {
            mp.put(s.charAt(r), mp.get(s.charAt(r)) - 1);
            while (l<=r && mp.get('Q') <= size &&
                   mp.get('W') <= size &&
                   mp.get('E') <= size &&
                   mp.get('R') <= size) {
                
                mp.put(s.charAt(l), mp.get(s.charAt(l)) + 1);
                ans = Math.min(ans, r - l + 1);
                l++;
            }
        }
        return ans;
    }
}
