class Solution {
    public String decryptMessage(String s) {
        String token[]=s.split(" ");
        StringBuilder sb=new StringBuilder();
         
        for(int i=0;i<token.length;i++)
        {
            String c=token[i];
            int idx=c.indexOf('#');
            String w=c.substring(0,idx);
            int k=Integer.parseInt(c.substring(idx+1));
            for(int j=0;j<w.length();j++)
            {
                char ch=w.charAt(j);
                int of=ch-'a';
                int sh=((of-k)%26+26)%26;
                sb.append((char) ('a'+sh));
            }
          if(i<token.length-1)
          {
              sb.append(' ');
          }
            
        }
        return sb.toString();
    }
}