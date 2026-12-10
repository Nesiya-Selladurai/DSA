class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int n=arr.length;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int cnt=0;
        if((sum/k)>=t){
            cnt++;
        }
        for(int i=k;i<n;i++){
            sum=sum-arr[i-k]+arr[i];
            if((sum/k)>=t){
                cnt++;
            }
        }
        return cnt;
    }
}