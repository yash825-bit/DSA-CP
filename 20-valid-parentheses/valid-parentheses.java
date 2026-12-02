class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        int i = 0;
        char[] stack = new char[n];

        for(int j = 0; j < n; j++)
        {
            char ch = s.charAt(j);

            if(i>0 && ((stack[i-1]=='(' && ch==')') || (stack[i-1]=='{' && ch=='}') || (stack[i-1]=='[' && ch==']')))
            {
                i--;
            }
            else
            {
                stack[i] = ch;
                i++;
            }
        }
        return i==0;
    }
}