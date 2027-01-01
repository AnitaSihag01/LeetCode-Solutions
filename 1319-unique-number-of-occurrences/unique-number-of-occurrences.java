class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashSet<Integer> set = new HashSet<>() ;
        HashMap<Integer,Integer> map = new HashMap<>() ;
        for( int i : arr ){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (int freq : map.values()){
            if(set.contains(freq)) return false;
            set.add(freq);
        }
        return true  ;
    }
}