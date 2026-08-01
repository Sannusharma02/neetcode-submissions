// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length()!= t.length()) return false;
//         HashMap<Character, Integer> sCount = new HashMap<>();
//         HashMap<Character, Integer> tCount = new HashMap<>();
//         for(int i = 0; i<s.length() ;i++){
//             sCount.put(s.charAt(i), sCount.getOrDefault(s.charAt(i),0)+1);
//             tCount.put(t.charAt(i), tCount.getOrDefault(t.charAt(i),0)+1);
//         }
//         return sCount.equals(tCount);
//     }
// }

class Solution {
    public boolean isAnagram(String s, String t) {
        char[] char1 = s.toCharArray();
        char[] char2 = t.toCharArray();
        Arrays.sort(char1);
        Arrays.sort(char2);
        if(Arrays.equals(char1,char2)) return true;
        return false;
    }
}

