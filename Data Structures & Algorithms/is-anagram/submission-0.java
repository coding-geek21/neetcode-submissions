class Solution {
    public boolean isAnagram(String s, String t) {
        
        HashMap<Character,Integer> map = new HashMap<>();
        
        if(s.length()!=t.length()){
            return false;
        }

        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                char ch=s.charAt(i);
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(s.charAt(i),1);
            }
        }

        for(int i=0;i<t.length();i++){
            char chs=t.charAt(i);
            if(!map.containsKey(t.charAt(i))){
                return false;
            }else {
                map.put(chs,map.get(chs)-1);
            }

        }

       for(Integer value: map.values()){
         if(value>0){
            return false;
         }
       }


        return true;
    }
}
