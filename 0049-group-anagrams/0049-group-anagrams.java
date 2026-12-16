class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String ,List<String>> hash=new HashMap<>();

        for(String word:strs){
            char[] chars=word.toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);

        
        if(!hash.containsKey(key)){
            hash.put(key,new ArrayList<>());
        }
        
        hash.get(key).add(word);
        }
        return new ArrayList<>(hash.values());
        
    }
}