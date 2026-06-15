public class Pattern2 {
    public static void main(String[] args) {
        int n=4;
        for(int row=1;row<2*n;row++){
            int space=row<=n?n-row:row-n;
            for(int spaces=1;spaces<space;spaces++){
                System.out.print(" ");
            }
            int cols=row<=n?row:2*n-row;
            for(int col=cols;col>=1;col--){
                System.out.print(col);
            }
            for(int k=2;k<=cols;k++){
                System.out.print(k);
            }
                System.out.println();

        }
    }
}
