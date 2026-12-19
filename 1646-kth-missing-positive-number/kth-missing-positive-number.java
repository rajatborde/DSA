class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n=arr.length-1;

        int l=0;
        int r=n;
        int temp=0;
        while(l<=r){
            int m = (l+r)/2;
            temp=arr[m]-m-1;
            
            if(temp<k)
                l=m+1;
            else
                r=m-1;
            
        }

        return l+k;
    }
}