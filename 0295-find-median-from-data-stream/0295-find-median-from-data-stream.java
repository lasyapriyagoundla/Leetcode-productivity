class MedianFinder {
    PriorityQueue<Integer> r=new PriorityQueue<>();
    PriorityQueue<Integer> l=new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {
       

    }
    
    public void addNum(int num) {
        if(l.isEmpty() || num<l.peek())
        {
            l.add(num);
        }
        else
        {
            r.add(num);
        }
        if(l.size()-r.size()>1)
        {
            r.add(l.poll());
        }
        else if(r.size()>l.size())
        {
            l.add(r.poll());
        }

    }
    
    public double findMedian() {
        
       if(l.size()==r.size())
       {
           return (l.peek()+r.peek())/2.0f;
       } 
       else if(l.size()>r.size())
       {
        return l.peek();
       }
       else
       {
        return r.peek();
       }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */