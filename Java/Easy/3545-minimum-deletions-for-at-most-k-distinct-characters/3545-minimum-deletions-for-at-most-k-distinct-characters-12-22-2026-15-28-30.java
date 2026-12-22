class Solution {
    public int minDeletion(String s, int k) {
        int[] ans=new int[26];
        Arrays.fill(ans,0);
        HashMap<Character,Integer>mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
            ans[s.charAt(i)-'a']++;
        }
        if(mp.size()==k || mp.size()<k){
            return 0;
        }
        Arrays.sort(ans);
        int rem=mp.size()-k;
        int min=0;
        for(int i=0;i<26 && rem>0;i++){
            if(ans[i]>0){
                min+=ans[i];
                rem--;
            }
        }
        return min;
    }
}