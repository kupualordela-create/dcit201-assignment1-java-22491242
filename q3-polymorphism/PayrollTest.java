// Name: KUPUALOR RAPHAEL DELALI| Student ID: 22491242 | Question: Q3 (Polymorphism)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Prof. Mensah", "STF-01", 6500.0),
            new HourlyEmployee("Kofi Addo", "STF-02", 40.0, 175.0),
            new CommissionEmployee("Esi Nyarko", "STF-03", 2000.0, 15000.0, 0.08),
            new Intern("Yaw Osei", "INT-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}