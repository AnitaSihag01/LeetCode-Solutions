class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length ;
        if( (long)n < (long)m * k ) return -1 ;
         int maxi = Integer.MIN_VALUE ;
         int mini = Integer.MAX_VALUE ;
         for( int i = 0 ; i < n ; i  ++ ){
             maxi = Math.max(maxi, bloomDay[i]);
             mini = Math.min(mini, bloomDay[i]);
         }
        int low = mini ;
        int high = maxi ;

        while ( low <= high ){
            int mid  = low + ( high - low ) /2 ;
            if( possible( bloomDay , mid , m, k ) == true){
                high = mid -1 ;
            }
            else{
                low = mid +1 ;
            }
        }
        return low ;
    }

    public static boolean possible ( int[] arr, int days , int m , int  k ){
        int cnt = 0 ; 
        int noOFBouq = 0 ;
        for( int i = 0 ; i < arr.length  ; i ++){
            if( arr[i ] <= days ){
                cnt ++ ;

                if( cnt == k ){
                    noOFBouq++ ;
                    cnt = 0 ;
                }
            }
            else{
                cnt = 0 ; 
            }
        }
        noOFBouq += ( cnt / k ) ;
        if( noOFBouq >= m) return true ; 

        return false ;
    }
}