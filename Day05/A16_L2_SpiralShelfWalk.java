
public class A16_L2_SpiralShelfWalk {  
     public static void main(String[] args) { 
              int[][] g = { {1,2,3}, {4,5,6}, {7,8,9} };
               int top = 0, bot = 2, left = 0, right = 2, cnt = 0;       
  System.out.print("Spiral Order: [");   
        while (top <= bot && left <= right) {  
          
          for (int c = left; c <= right; c++)
             System.out.print((cnt++ > 0 ? ", " : "") + g[top][c]);
             top++;        
                  for (int r = top; r <= bot; r++)
                     System.out.print(", " + g[r][right]);
                     right--;     
                             if (top <= bot) {
                               for (int c = right; c >= left; c--) 
                                System.out.print(", " + g[bot][c]);
                               bot--;
                               }           
                                 if (left <= right) {
                                   for (int r = bot; r >= top; r--) 
                                    System.out.print(", " + g[r][left]);
                                   left++;
                                   }     
                                      }   
                                            System.out.println("]");  
                                             } 
                                            }