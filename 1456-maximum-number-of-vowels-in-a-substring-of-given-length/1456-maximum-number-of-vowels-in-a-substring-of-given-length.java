class Solution {
    public boolean isVowel(char ch)
    {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
        {
            return true;
        }
        return false;
    }
    public int maxVowels(String s, int k) {
       int n=s.length();
       int c=0,l=0;
    
       char[] ch=s.toCharArray();
       for(int i=0;i<k;i++)
       {
          if(isVowel(ch[i]))
          {
            c++;
          }
       }
       int max=c;
       for(int i=k;i<n;i++)
       {
        if(isVowel(ch[i]))
        {
            c++;
        }
        if(isVowel(ch[i-k]))
        {
            c--;
        }
        max=Math.max(max,c);
       }
       return max;
    }
}