public class lab1{
    public static void main(String[] args) {
        long[] n = arrayN();
        double[] x = arrayX();
        double[][] w = arrayW(n, x);
        printMatrix(w);
    }
    public static long[] arrayN(){
        long[] n = new long [16];
        for (int i=0; i < n.length; i++){
            n[i] = 19 - i;
        }
        return n;
    }
    public static double[] arrayX(){
        double[] x = new double[13];
        for (int i=0; i <x.length; i++){
            x[i]=-6.0 + Math.random() * 16.0;
        }
        return x;
    }
    public static double calcW(long n, double x){
        if (n == 7) {
            return 1/2 / (Math.atan(Math.exp(-Math.abs(x)))+1);
        } else if (n==4 || n==5 || n==6 || n==8 || n==10 || n==12 || n==14 || n==19){
            return Math.cbrt(0.25 * (Math.cbrt(x)+0.25));
        } else {
            return Math.sin(Math.asin(1/Math.exp(Math.abs(x))));
        }
    }
    public static double[][] arrayW(long[] n, double[] x){
        double[][] w = new double[16][13];
        for (int i = 0; i<16; i++){
            for (int j = 0; j<13; j++){
                w[i][j] = calcW(n[i], x[j]);
            }
        }
        return w;
    }
    public static void printMatrix(double[][] matrix) {
        for (int i =0; i<matrix.length; i++){
            for (int j =0; j<matrix[i].length; j++){
                System.out.printf("%10.3f", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
