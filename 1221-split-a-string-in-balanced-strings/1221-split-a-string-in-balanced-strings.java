class Solution {
    public int balancedStringSplit(String s) {
        int substring = 0;
        int countR = 0;
        int countL =0;
        for(int i = 0 ; i< s.length() ;i++){
            if(s.charAt(i) == 'R'){
                countR++;
            }
            else{
                countL++;
            }
            if(countR == countL){
                substring++;
                countL = 0;
                countR = 0;
            }
        }
        return substring;
    }
}