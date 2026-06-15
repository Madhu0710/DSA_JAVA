import java.util.*;
public class Pattern3 {
    public static void main(String[] args) {
        int n=4;
        for(int row=1;row<2*n;row++){
            for(int col=1;col<2*n;col++){
                System.out.print(n-(Math.min(Math.min(col-1,row-1),Math.min((2*n-1)-row,(2*n-1)-col)))+" ");
            }
            System.out.println();
        }
    }
}
