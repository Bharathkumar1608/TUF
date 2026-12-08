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
        return list.get(n/2);
    }
}