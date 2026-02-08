package bt5;

public class Main {
    public static void main(String[] args) {

        Employee e1 = new OfficeStaff("An", 8000000);
        Employee e2 = new Manager("Binh", 15000000, 5000000);

        Employee[] list = { e1, e2 };

        for (Employee e : list) {
            System.out.println("Nhan vien: " + e.getName());
            System.out.println("Luong cuoi: " + e.calculateSalary());

            if (e instanceof BonusCalculator b) {
                System.out.println("Thuong KPI: " + b.getBonus());
            } else {
                System.out.println("Thuong KPI: 0");
            }

            System.out.println();
        }
    }
}
