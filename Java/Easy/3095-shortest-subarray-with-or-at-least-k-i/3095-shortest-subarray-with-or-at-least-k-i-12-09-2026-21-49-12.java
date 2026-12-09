class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0,maxlen=Integer.MAX_VALUE,x=0;
        while(r<n){
            x=x|nums[r];
            while(l<=r && x>=k){
                maxlen=Math.min(maxlen,r-l+1);
               l++;
                x=0;
                for (int i = l; i <= r; i++) {
                    x |= nums[i];
                }
            }
            r++;
        }
        return maxlen==Integer.MAX_VALUE ? -1:maxlen;
    }
}