class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int n=s.length();
        int one=0,zero=0;
        int l=0,r=0,len=0;
        while(r<n){
            if(s.charAt(r)=='0'){
                zero++;
            }
            else{
                one++;
            }
            while(l<r && (zero>k && one>k)){
                if(s.charAt(l)=='0'){
                    zero--;
                }
                else{
                    one--;
                }
                l++;
            }
            len+=(r-l+1);
            r++;
        }
        return len;
    }
}