class Solution {
    public int findLength(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        int maxlen=0;
        for(int r=0;r<n ;r++){
            for(int l=0;l<m;l++){
            int y=l,x=r;
            int cnt=0;
            while(x<n && y<m && nums2[y]==nums1[x]){
                cnt++;
                x++;
                y++;
            }
            maxlen=Math.max(maxlen,cnt);
        }
        }
        return maxlen;
    }
}