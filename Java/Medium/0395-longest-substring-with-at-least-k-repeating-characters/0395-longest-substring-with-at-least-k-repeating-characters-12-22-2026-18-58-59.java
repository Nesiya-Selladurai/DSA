class Solution {
    public int longestSubstring(String s, int k) {
        return help(s.toCharArray(),0,s.length(),k);
    }
    static int help(char[] ch,int s,int e,int k){
        if(e-s<k){
            return 0;
        }
        int[] f=new int[26];
        for(int i=s;i<e;i++){
            f[ch[i]-'a']++;
        }
        for(int i=s;i<e;i++){
            if(f[ch[i]-'a']<k){
                int j=i+1;
                while(j<e && f[ch[j]-'a']<k){
                    j++;
                }
                return Math.max(help(ch,s,i,k),help(ch,j,e,k));
            }
        }
        return e-s;
    }
}