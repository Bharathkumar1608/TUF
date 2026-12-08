class MedianFinder {
    ArrayList<Integer> list;
    public MedianFinder() {
        list=new ArrayList<>();
    }

    public void addNum(int num) {
        list.add(num);
    }

    public double findMedian() {
        Collections.sort(list);
        int n=list.size();
        if(n%2==0){
            double x=list.get(n/2);
            double y=list.get(n/2-1);
            return (x+y)/2;
        }
        return list.get(n/2);
    }
}