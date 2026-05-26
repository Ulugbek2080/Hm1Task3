public class CreditPaymentService {
    public int calculate(int sum, double procent, int month) {
        double monthlyRate = procent / 12 / 100;
        double first = monthlyRate * Math.pow(1 + monthlyRate, month);
        double second = Math.pow(1 + monthlyRate, month) - 1;
        return (int) (sum * (first / second));
    }
}