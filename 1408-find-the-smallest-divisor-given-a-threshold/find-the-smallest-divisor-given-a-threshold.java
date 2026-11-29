class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        if(nums.length > threshold) return -1 ;
        int low = 1 ;
        int maxi = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length; i++){
            maxi = Math.max(maxi, nums[i]);
        }
         int high = maxi ;
         while( low <= high ){ 
            int mid = low + ( high - low ) / 2 ;
            if(sumOfD(nums,mid) <= threshold) {
               // low= mid ;
                 high = mid - 1 ;
            }
            else{
                low = mid + 1;
            }
         }
         return low ;
    }

    public int sumOfD( int [] arr ,int  k){
        int sum = 0 ; 
        int n = arr.length ;
        for( int i = 0 ; i< n ; i ++ ){
            sum = sum +(int) Math.ceil ((double) (arr[i]) / (double) (k));
        }
        return sum ;
    }
}