class Solution {
    public int longestBeautifulSubstring(String w) {
        int n=w.length();
        int vlen=0,curr=0;
        int maxlen=0;
        for(int i=0;i<n;i++){
            if(i>0 && w.charAt(i)<w.charAt(i-1)){
                vlen=0;
                curr=0;
            }
            curr++;
            if(i==0 || w.charAt(i)!=w.charAt(i-1)){
                vlen++;
            }
            if(vlen==5){
                maxlen=Math.max(maxlen,curr);
            }
        }
        return maxlen;
    }
}