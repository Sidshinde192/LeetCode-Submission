class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> map = new HashMap<>();


        for(String word : strs){
            Map<Character, Integer> freq = new HashMap<>();

            for(char ch : word.toCharArray()){
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            }

            if(!map.containsKey(freq)){
                List<String> temp = new ArrayList<>();
                temp.add(word);
                map.put(freq, temp);
            }
            else{
                List<String> temp = map.get(freq);
                temp.add(word);
            }
        }

        List<List<String>> ans = new ArrayList<>();

        for(List<String> res : map.values()){
            ans.add(res);
        }

        return ans;
    }
}