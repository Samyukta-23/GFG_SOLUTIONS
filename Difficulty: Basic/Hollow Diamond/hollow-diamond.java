class Solution {
    void printPat(int n) {
        // code here
        for(int i=1;i<=n;i++){
            for(int j=n*2 - i*2;j>=1;j--){
                System.out.print(" ");
            }
            System.out.print(" *");
            if(i>1){
                for(int j=1;j<=2*(i+i-2)-1;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
            
        }
        for(int i=n-1;i>=1;i--){
            for(int j=1;j<=n*2 - i*2;j++){
                System.out.print(" ");
            }
            System.out.print(" *");
            if(i>1){
                for(int j=2*(2*i-2)-1;j>=1;j--){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}