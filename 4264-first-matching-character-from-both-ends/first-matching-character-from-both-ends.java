class Solution {
    public int firstMatchingIndex(String s) {
        
        int fp = 0;
        int sp = s.length()-1;

        while(fp <= sp) {
            if(s.charAt(fp) == s.charAt(sp)){
                return fp;
            }
            fp++;
            sp--;
        }

        return -1;
    }
}