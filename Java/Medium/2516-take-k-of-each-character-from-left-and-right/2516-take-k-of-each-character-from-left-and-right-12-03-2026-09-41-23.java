class Solution {
    public int takeCharacters(String s, int k) {
       int n=s.length();
       int l=0;
       int maxlen=0;
       int[] f=new int[3];
       for(char c:s.toCharArray()){
            f[c-'a']++;
       } 
       for(int i:f){
        if(i<k){
            return -1;
        }
       }
        for(int r=0;r<n;r++){
            f[s.charAt(r)-'a']--;
            while(f[0]<k || f[1]<k || f[2]<k){
                f[s.charAt(l)-'a']++;
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
        }
        return n-maxlen;
    }
}