package gr.aueb.cf.ch1;

public class Main {

    public static void main(String[] args) {

        System.out.println("Hello World!");
    }

    public static void sayHello(String message){
        System.out.println(message);
    }

    public static int mod(int a, int b) {
        if (b == 0) return 0;
        return a % b;
    }
    public static int div(int a, int b){
        if (b == 0) return 0;
        return a / b;

    }
}
