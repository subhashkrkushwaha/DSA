package Stack;

import java.util.Arrays;
import java.util.Stack;

public class AsteroidCollision {
     public static int[] asteroidCollision(int[] asteroids) {
         Stack<Integer> st = new Stack<>();
         for (int n : asteroids) {
             if (st.isEmpty()) {
                 st.push(n);
             } else if (!st.isEmpty() && Math.abs(st.peek()) == Math.abs(n) && st.peek() != n) {
                 st.pop();
             }else if(st.peek() > 0 && n > 0 || st.peek() < 0 && n > 0) {
                 st.push(n);
             }else if (!st.isEmpty() && st.peek() > 0 && n < 0 || st.peek() < 0 && n > 0) {
                 int x = Math.abs(st.peek());
                 int y = Math.abs(n);
                 if (x > y) {
                     int r = st.pop();
                     st.push(r);
                 } else {
                     st.pop();
                     st.push(n);
                 }
             }
         }
         int[] ans = new int[st.size()];
         for (int i = 0; i < st.size(); i++) {
             ans[i] = st.get(i);
         }
         return ans;
     }
      public static void main(String[] args) {
//       int[] asteroids ={5,10,-5};
       int[] asteroids ={10,2,-5};
//       int[] asteroids ={5,10,-5};
          System.out.println(Arrays.toString(asteroidCollision(asteroids)));
    }
}
