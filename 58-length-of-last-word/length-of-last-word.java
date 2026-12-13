class Solution {
    public int lengthOfLastWord(String s) {
        int count=0;
        boolean bool=false;
        for(int i=s.length()-1;i>=0;i--)
        {
            if(s.charAt(i)!=' ')
            {
                bool=true;
                count++;
                // if(count!=0&&bool=false)
                // {
                //     break;
                // }
                
            }
            else{
                bool=false;
            }
            if(count!=0&&bool==false)
                {
                    break;
                }
        }
        return count;
    }
}