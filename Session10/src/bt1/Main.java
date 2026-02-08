package bt1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ban kinh hinh tron: ");
        double r = sc.nextDouble();
        Shape circle = new Circle(r);

        System.out.print("Nhap chieu rong HCN: ");
        double w = sc.nextDouble();
        System.out.print("Nhap chieu cao HCN: ");
        double h = sc.nextDouble();
        Shape rect = new Rectangle(w, h);

        System.out.println("Circle area: " + circle.getArea());
        System.out.println("Circle perimeter: " + circle.getPerimeter());

        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Rectangle perimeter: " + rect.getPerimeter());
    }
}
