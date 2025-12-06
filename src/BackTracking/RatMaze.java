package BackTracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RatMaze {
// helper
    public static void helper(List<List<Integer>> mat,int r,int c,String path,ArrayList<String> ans,ArrayList<ArrayList<Boolean>> vis){
       int n = mat.size();
        if(r<0 || c<0 || r>=n || c >=n || mat.get(r).get(c)==0 || mat.get(r).get(c) == -1){//vis.get(r).get(c) == true
            return ;
        }
        if(r == n-1 && c == n-1){ //ans
            ans.add(path);
            return;
        }
//         vis.get(r).set(c,true); //Visit
        mat.get(r).set(c,-1);
        helper(mat,r+1,c,path+"D",ans,vis); //down
        helper(mat,r-1,c,path+"U",ans,vis); //up
        helper(mat,r,c-1,path+"L",ans,vis); //left
        helper(mat,r,c+1,path+"R",ans,vis); //Right
//        vis.get(r).set(c,false);//unvegit
        mat.get(r).set(c,1);
    }

// complete this function
    public static ArrayList<String> findMat(List<List<Integer>> mat){
        int n =mat.size();
        ArrayList<String> ans=new ArrayList<>();

        // track which path follow // using extra space
        ArrayList<ArrayList<Boolean>> vis= new ArrayList<>();
/*        for (int i = 0; i < n; i++) {
            ArrayList<Boolean> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(false); // initialize every cell as false
            }
            vis.add(row);
        }*/
        String path="";
         helper(mat,0,0,path,ans,vis);
      return ans;
    }

    public static void main(String[] args) {
        List<List<Integer>> mat = new ArrayList<>(Arrays.asList(
                Arrays.asList(1,0,0,0),
                Arrays.asList(1,1,0,1),
                Arrays.asList(1,1,0,0),
                Arrays.asList(0,1,1,1)));
        // calling function
        ArrayList<String> ans = findMat(mat);
        //for print answer
        for(String path: ans){
            System.out.println(path);
        }
        // for print mize
        int n=mat.size();
        for(int i=0;i<n ;i++){
            for(int j=0;j<n;j++){
                System.out.print( mat.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }
}
