package j5recursion;
public class basic {
    public static void main(String[] args) {
        print1(1) ;
    }
    static void print1(int n) {
        if(n == 5){
            System.out.println(n);
            return ;
        }
        print1(n+1) ;
    }
}





