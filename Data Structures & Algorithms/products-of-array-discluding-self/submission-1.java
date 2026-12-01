class Solution {
    public int[] productExceptSelf(int[] nums) {
        
     int[] prefix=new int[nums.length];
     int[] suffix=new int[nums.length];
     int val=1;
     for(int i=0;i<nums.length;i++){
        if(i==0){
            prefix[i]=1;
        }else{
            val*=nums[i-1];
            prefix[i]=val;
        }
        
        
     }   

     int[] result=new int[nums.length];
     int val2=1;
     for(int i=nums.length-1;i>=0;i--){
        if(i==nums.length-1){
            suffix[i]=1;
        }else{
            val2*=nums[i+1];
            suffix[i]=val2;
        }
     } 
      
      for(int i=0;i<nums.length;i++){
        result[i]=suffix[i]*prefix[i];
      }

      return result;

    }
}  
