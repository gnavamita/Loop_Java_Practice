package javaPrograms;

public class fibonacci {
    public static void main(String[] args) {

        int n =10;
        int first = 0;
        int second = 1;
        int nextnum;

        for (int i=1; i<=n;i++){
            System.out.print(first+ ", ");
            nextnum = first+ second;
            first= second;
            second= nextnum;
        }
    }
}
