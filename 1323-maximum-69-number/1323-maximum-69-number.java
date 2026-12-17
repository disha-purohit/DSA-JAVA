class Solution {
    public int maximum69Number (int num) {
        String s = num + "";
        char[] ch = s.toCharArray();
        for(int i =0 ; i  < ch.length ; i++){
            if(ch[i] == '6'){
                ch[i] ='9';
                break;
            }
         }
          s = new String(ch);
        int ans = Integer.parseInt(s);
        return ans;
        
    }
}