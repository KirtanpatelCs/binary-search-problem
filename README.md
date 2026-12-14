class Solution {
    
    boolean check(int[] arr, int k, int dis) {
        
        int cow = 1, prev = arr[0];
        
        for(int i = 1 ; i < arr.length ; i++) {
            if (arr[i] - prev >= dis) {
                cow += 1;
                prev = arr[i];
            }
        }
        if (cow >= k)
            return true;
        return false;
         
    }
    public int aggressiveCows(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        
        int low = 1, high = arr[arr.length - 1];
        while(low < high) {
             int mid = (low + high + 1) / 2;
             
             boolean ispossible = check(arr, k, mid);
             
             if (ispossible) {
                 low = mid;
             } else {
                 high = mid - 1;
                 
             }
        } 
        return high;
        
    }
}
