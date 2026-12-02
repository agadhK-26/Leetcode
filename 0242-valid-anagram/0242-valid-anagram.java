class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }
        
       for(int j=0;j<t.length();j++){
        char ch = t.charAt(j);
        if(map.containsKey(ch)){
            if(map.get(ch)==1){
                map.remove(ch);
            }
            else{
                map.put(ch,map.get(ch)-1);
            }
        }
        else{
            return false;
        }
       }
        
        return map.isEmpty();
    }
}