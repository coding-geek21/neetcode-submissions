class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List<String>>map=new HashMap<>();
        List<List<String>>result=new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            char[] chars=strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted=new String(chars);

            if(!map.containsKey(sorted)){
                ArrayList<String>str=new ArrayList<>();
                str.add(strs[i]);
                map.put(sorted,str);
            }else{
               var list=map.get(sorted);
               list.add(strs[i]); 
            }

        }

        for(List<String> value:map.values()){
            result.add(value);
        }


        return result;
    }
}
