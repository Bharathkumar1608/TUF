class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      HashMap<String,List<String>> map=new HashMap<>();
      List<List<String>> list=new ArrayList<>();
      int n=strs.length;
      for(int i=0;i<n;i++){
        String str=sort(strs[i]);
        if(map.containsKey(str)){
            List<String> dum=map.get(str);
            dum.add(strs[i]);
        }
        else{
            List<String> d=new ArrayList<>();
            d.add(strs[i]);
            map.put(str,d);
        }
      }
      for(Map.Entry<String,List<String>> e:map.entrySet()){
        list.add(e.getValue());
      }
      return list;
    }
    static String sort(String str){
        char[] carr=str.toCharArray();
        Arrays.sort(carr);
        return new String(carr);
    }
}
