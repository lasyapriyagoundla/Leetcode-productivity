import java.util.*;
class Solution {
    public int candyDistribution(int numA, int numC) {

            int time=0;
        while(true)
        {
            int ads=Math.min(4,numA);
            int chi=12-ads;
            if(chi>=numC+1)
            {
                return time;
             
            }
            else
            {
                numA=numA-ads;
                numC=numC-chi;
                time=time+5;
                
            }
        }
        
    }
}