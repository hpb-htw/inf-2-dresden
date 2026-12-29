public class OperatorPrio {

    public static void main(String[] args) {
        double hohe = 12.3;
        double breite = 3.4;
        double umfang = (hohe + breite) * 2; // () erhöhrt die Priorität des Operator
        // Trennung von Berechnung und Ausgabe: vernüftige Variablenamen
        System.out.println("Der Umfang beträgt: " + umfang);
    }
}