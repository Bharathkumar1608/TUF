class Solution {
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        int cnt=0;
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        int i=Student.length-1;
        int j=Cookie.length-1;
        while(i>=0 && j>=0){
            if(Cookie[j]>=Student[i]){
                i--;
                j--;
                cnt++;
            }
            else{
                i--;
            }
        }
        return cnt;
    }
}