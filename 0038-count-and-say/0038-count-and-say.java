class Solution {
    public String countAndSay(int n) {
        String ans = "1";
        for(int i = 1; i< n ; i++){
            StringBuilder sb = new StringBuilder();
            int j = 0;
            while (j < ans.length()){
                char digit = ans.charAt(j);
                int count = 0;
                while( j < ans.length() && ans.charAt(j) == digit){
                    count++;
                    j++;
                }
                sb.append(count);
                sb.append(digit);
            }
 ans = sb.toString();
        }
        return ans;
    }
}