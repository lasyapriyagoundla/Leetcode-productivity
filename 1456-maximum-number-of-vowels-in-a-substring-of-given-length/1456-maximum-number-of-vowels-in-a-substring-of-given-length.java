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
       int max=Integer.MIN_VALUE;
       //HashMap<Character,Integer> mp=new HashMap<>();
       for(int r=0;r<n;r++)
       {
        //char ch[]=s.toCharArray();
        if(isVowel(s.charAt(r)))
        {
            c++;
        }
        //mp.put(ch[r],mp.getOrDefault(ch[r],0)+1);
        if(r-l+1==k)
        {
            //mp.put(s.charAt(l),mp.getOrDefault(s.charAt(),0)+1);
            max=Math.max(max,c);
            if(isVowel(s.charAt(l)))
            {
                c--;
            }
                l++;
            

        }
        
       } 
       return max;
    }
}