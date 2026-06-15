public class Pattern1 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            int spaces=n-i;
            for(int space=1;space<=spaces;space++){
                System.out.print(" ");
            }
            for(int cols=i;cols>1;cols--){
                System.out.print(cols+" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print(k+" ");
            }
System.out.println();
        }
    }
}
