public class Print_N_to_1_Recursion {
    public static void Decrement_Printer(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        Decrement_Printer(n-1);
    }
    public static void main(String[] args) {
        Decrement_Printer(5);
    }
}
