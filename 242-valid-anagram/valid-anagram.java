import java.util.Arrays;
class Solution {
    public boolean isAnagram(String s, String t) {
    if(s.length()!=t.length()){
        return false;
    }
    char[] v=s.toCharArray();
    char[] a=t.toCharArray();
    
    Arrays.sort(v);
    Arrays.sort(a);

    return Arrays.equals(v,a);
    }
}