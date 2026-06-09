package practis;

public class TappingRainWater {

    public static int trap(int[] height) {

//        int man=height[0];
//        int sum=0;
//        for(int i=1;i<height.length;i++){
//            if( height[i] > man ){
//                man=Math.max(man,height[i]);
//            }else{
//                sum+=man-height[i];
//            }
//        }

        int start=0,end=height.length-1;
        int mans=height[0];
        int mane=height[end];
        int sum=0;
        while(start<end){

            if(height[start]<=height[end]){
                       if(mans < height[start]){
                           mans=Math.max(mans,height[start]);
                       }else {
                           sum+=mans-height[start];
                       }
               start++;
            }else if(height[start]>=height[end]){
                if(height[end]>mane){
                    mane=Math.max(mane,height[end]);
                }else {
                    sum+=mane-height[end];
                }
                end--;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
     int[]  height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }
}
