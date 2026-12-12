class Solution {
    public String reverseVowels(String s) {
        s.toLowerCase();
        int l=0,r=s.length()-1;
      
            char ch[]=s.toCharArray();
            while(l<r)
               {
            if(ch[l] != 'a' && ch[l] != 'e' && ch[l] != 'i' && ch[l] != 'o' && ch[l] != 'u' &&
                ch[l] != 'A' && ch[l] != 'E' && ch[l] != 'I' && ch[l] != 'O' && ch[l] != 'U')
            {
                l++;
            }
            else if(ch[r] != 'a' && ch[r] != 'e' && ch[r] != 'i' && ch[r] != 'o' && ch[r] != 'u' &&
                       ch[r] != 'A' && ch[r] != 'E' && ch[r] != 'I' && ch[r] != 'O' && ch[r] != 'U')
            {
                r--;
            }
            else
            {
                 char t=ch[l];
                 ch[l]=ch[r];
                 ch[r]=t;
                 l++;
                 r--;

            }

               
        }
        return new String(ch);

    }
}