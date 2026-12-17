class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0;
        int k = flowerbed.length;
        if(k == 1 && flowerbed[0] == 0) {
            flowerbed[0] = 1;
             count++;
        }
else if(k > 1 && flowerbed[0] == 0 && flowerbed[1] == 0) {
    flowerbed[0] = 1;
    count++;
}
        if(flowerbed[k-1] ==0 && flowerbed[k-2] ==0){
            flowerbed[k-1] = 1;
            count++;
        }
        for(int i = 1 ; i< flowerbed.length -2; i++){
            if(flowerbed[i] == 0){
                if(flowerbed[i+1] ==0 && flowerbed[i-1] == 0 ){
                    flowerbed[i] = 1;
                    count++;
                }
                }
            }
           if(count >=n){
                    return true;
           }
           return false; 
        }

    }
