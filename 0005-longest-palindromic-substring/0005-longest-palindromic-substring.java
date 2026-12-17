class Solution {
    public int palind(String s,int l,int r)
    {
        while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r))
        {
           
                l--;
                r++;
            
        }
        return r-l-1;
    }
    public String longestPalindrome(String s) {
     int st=0,en=0;
      for(int i=0;i<s.length();i++)
      {

        int o=palind(s,i,i);
        int e=palind(s,i,i+1);
        int max=Math.max(o,e);
        if(max>en-st)
        {
             st=i-(max-1)/2;
             en=i+max/2;
        }


      }
      return s.substring(st,en+1); 
    }
}