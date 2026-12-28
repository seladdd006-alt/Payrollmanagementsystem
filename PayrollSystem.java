package payrollystem;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PayrollSystem {

    public static void main(String[] args) {

        // 1. إنشاء قائمة الموظفين
        List<Employee> employees = new ArrayList<>();


        // 2. إنشاء كائنات الموظفين

        Employee e1 = new FullTimeEmployee(
                "E01", "Mohamed", 3000,
                LocalDate.of(2022, 1, 10), 500);

        Employee e2 = new FullTimeEmployee(
                "E02", "Sara", 4000,
                LocalDate.of(2020, 5, 15), 700);

        Employee e3 = new ContractorEmployee(
                "E03", "Maha",
                LocalDate.of(2023, 3, 20), 20, 100);

        Employee e4 = new ContractorEmployee(
                "E04", "Mona",
                LocalDate.of(2021, 6, 12), 25, 120);


        // 3. إضافة الموظفين إلى القائمة

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);


        // 4. تحديد تقييم الأداء

        double performanceScore = 4.5;


        // 5. عرض معلومات الموظفين

        System.out.println("===== EMPLOYEES INFORMATION =====");

        for (Employee employee : employees) {
            System.out.println(employee);
        }


        // 6. ترتيب الموظفين حسب المرتب الصافي

        Collections.sort(employees);

        System.out.println("\n===== SORTED BY NET SALARY =====");

        for (Employee employee : employees) {
            System.out.println(employee);
        }


        // 7. ترتيب الموظفين حسب تاريخ التوظيف

        employees.sort(
                Comparator.comparing(Employee::getJoinDate)
        );

        System.out.println("\n===== SORTED BY JOIN DATE =====");

        for (Employee employee : employees) {

            System.out.println(
                    employee.getName() + " - "
                    + employee.getJoinDate()
            );
        }


        // 8. تجهيز متغيرات الضرائب والمكافآت

        double totalTax = 0;
        double totalBonus = 0;


        // 9. حساب الضرائب والمكافآت

        System.out.println("\n===== TAX AND BONUS DETAILS =====");

        for (Employee employee : employees) {

            double tax = employee.calculateTax();

            double bonus = employee.calculateBonus(performanceScore);

            totalTax = totalTax + tax;

            totalBonus = totalBonus + bonus;

            System.out.println(
                    employee.getName()
                    + " | Tax: " + tax
                    + " | Bonus: " + bonus
            );
        }


        // 10. عرض النتائج النهائية

        System.out.println("\n===== FINAL RESULTS =====");

        System.out.println("Total Tax: " + totalTax);

        System.out.println("Total Bonus: " + totalBonus);

        System.out.println(
                "Total Payroll Cost: " + (totalTax + totalBonus)
        );

    }
}
