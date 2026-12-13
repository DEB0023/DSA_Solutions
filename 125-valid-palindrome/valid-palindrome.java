class Solution {
    public boolean isPalindrome(String s) {
        String str1="";
        String str2="";
        for(int i=0;i<=s.length()-1;i++)
        {
            if(Character.isLetterOrDigit(s.charAt(i)))
            {
                str1+=Character.toLowerCase(s.charAt(i));
            }
        }
        for(int j=s.length()-1;j>=0;j--)
        {
            if(Character.isLetterOrDigit(s.charAt(j)))
            {
                str2+=Character.toLowerCase(s.charAt(j));
            }
        }
        if(str1.equals(str2))
        {
            return true;
        }
        return false;
    }
}