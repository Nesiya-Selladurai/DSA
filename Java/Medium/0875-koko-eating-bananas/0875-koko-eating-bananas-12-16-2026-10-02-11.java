class Solution {
    static int find(int[] arr, int k){
        int n=arr.length;
        int total=0;
        for(int i=0;i<n;i++){
            total+=Math.ceil((double)arr[i]/(double)k);
        }
        return total;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int low=1,high=0;
        for(int i=0;i<n;i++){
            high=Math.max(high,piles[i]);
        }
        int ans=0;
        while(low<=high){
            int mid=(high+low)/2;
            int t=find(piles,mid);
            if(t<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}