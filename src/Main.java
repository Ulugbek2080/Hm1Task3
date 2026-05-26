
public class Main {
    public static void main(String[] args) {

        CreditPaymentService service = new CreditPaymentService();
        double procent = 9.99;
        int sum = 1000000;
        int years = 3;
        int A = service.calculate(sum, procent, years * 12);
        System.out.println(A);

    }
}