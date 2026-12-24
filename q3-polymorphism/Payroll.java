// Name: 22491242 | Student ID: 22491242 | Question: Q3 (Polymorphism)

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return 0.10 * e.calculatePay();
    }

    public static double calculateBonus(Employee e, double percent) {
        return (percent / 100.0) * e.calculatePay();
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee c) {
            return c.getName() + " made GHS " + String.format("%.2f", c.getSalesTotal()) + " in sales.";
        }
        return e.getName() + " is on a fixed amount (GHS " + String.format("%.2f", e.calculatePay()) + ").";
    }
}