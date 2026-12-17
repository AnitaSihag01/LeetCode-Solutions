class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = maxi(weights);
        int high = sum(weights) ;

        while( low <= high ){
            int mid = low + ( high - low ) /2 ;
            int NumberOfDays = findDays(weights , mid) ;
            if(NumberOfDays <= days){
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }
        }
        return low ;
    }

    static int findDays(int []arr , int cap){
        int days = 1 ;
        int load =  0 ;
        for( int i = 0 ; i < arr.length ; i ++ ){
            if( arr[i] + load > cap){
                days += 1 ;
                load = arr[i];
            }
            else{
                 load += arr[i];
            }
        }
        return days ;
    }

    static int maxi( int[] arr) {
        int max = arr[0] ;
        for( int i =1 ; i< arr.length ; i ++ ){
            if(max < arr[i]){
                max = arr[i];
            }
        } 
        return max ;
    }

     static int sum( int[] arr) {
        int sum = 0 ;
        for( int  i=  0; i < arr.length ; i ++ ){
            sum += arr[i];
        }
        return sum ;
     }
}