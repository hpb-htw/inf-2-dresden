
public class Datentypen {
    public static void main(String[] args) {
       int i = 14/5; // jenachdem was man haben möchte, meistens ungewünscht
       double n = 14/5; // bug
       double m = 14.0/5.0; // OK
       System.out.println("i: " + i + " n: " + n + " m: " + m);
    }
}
