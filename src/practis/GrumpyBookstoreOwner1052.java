package practis;

public class GrumpyBookstoreOwner1052 {
    public static  int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int ans=0,assum=0,am=0,maxi=0;
        for(int i=0;i<customers.length;i++) {
            if (grumpy[i] == 0) {
                assum += customers[i];
            }
        }
            //optimaztion
            int extra=0;
            for(int j=0;j<minutes;j++){
                if(grumpy[j]==1){
                    extra+=customers[j];
                }
            }
            for(int right=minutes;right<customers.length;right++){
                int extracm=extra;
                    if(grumpy[right-minutes]==1){        // left
                        extracm-=customers[right-minutes];
                }
                    if(grumpy[right]==1){       //right
                        extracm+=customers[right];
                }
                    extra=extracm;
                maxi=Math.max(maxi,extracm);
            }
//            int m=i;
//            am=0;
//            while(  m <i+minutes  && m < customers.length){
//                if(grumpy[m]==0){
//                    m++;
//                    continue;
//                }else {
//                    am+=customers[m];
//                    m++;
//                }
//            }
//
//            maxi=Math.max(maxi,am);

       ans=assum+maxi;
        return ans;
    }

    public static void main(String[] args){
     int[] customers = {1,0,1,2,1,1,7,5};int[] grumpy = {0,1,0,1,0,1,0,1};int minutes =3 ;
//     int[] customers = {1};int[] grumpy = {0};int minutes =1;
        System.out.println(maxSatisfied(customers, grumpy, minutes));
    }
}
