class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0  ;
        int sumB = 0;
        for(int i = 0; i< aliceSizes.length ; i++){
            sumA += aliceSizes[i];
        }
         for(int i = 0; i< bobSizes.length ; i++){
            sumB += bobSizes[i];
        }
       int diff = (sumB - sumA) / 2; 
       HashSet<Integer> set = new HashSet<>();
       for(int i = 0; i< aliceSizes.length ; i++){
            set.add(aliceSizes[i]);
        }  
         for(int i = 0; i< bobSizes.length ; i++){
            if(set.contains(bobSizes[i] - diff)){
                return new int [] { bobSizes[i] - diff , bobSizes[i] };
            }
         }return new int[0];
        

        

    }
}