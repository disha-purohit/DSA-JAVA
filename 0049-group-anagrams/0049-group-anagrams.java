class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> map = new HashMap<>();
        for(String s : strs){
            int [] freq = new int[26];
            for(int i = 0 ; i < s.length() ; i++){
                freq[s.charAt(i) - 'a']++;
            }
            String code = Arrays.toString(freq);
            if(!map.containsKey(code)){
               ArrayList<String> list = new ArrayList<>();
               list.add(s);
               map.put(code , list);
            }
            else{
                map.get(code).add(s);
            }

        }
        return new ArrayList<>(map.values());
    }
}