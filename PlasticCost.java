import java.util.Scanner;

// 2D sheet class
class TwoD {
    double length, breadth;

    TwoD(double l, double b) {
        length = l;
        breadth = b;
    }

    double calculateArea() {
        return length * breadth;
    }

    double costOfSheet() {
        return calculateArea() * 40;   // Rs 40 per square ft
    }
}

// 3D box class inheriting from 2D
class ThreeD extends TwoD {
    double height;

    ThreeD(double l, double b, double h) {
        super(l, b);   // call parent constructor
        height = h;
    }

    double calculateVolume() {
        return length * breadth * height;
    }

    double costOfBox() {
        return calculateVolume() * 60;   // Rs 60 per cubic ft
    }
}

public class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 2D Sheet
        System.out.println("Enter length and breadth of 2D plastic sheet:");
        double l = sc.nextDouble();
        double b = sc.nextDouble();

        TwoD sheet = new TwoD(l, b);
        System.out.println("Cost of 2D plastic sheet = Rs " + sheet.costOfSheet());

        // 3D Box
        System.out.println("\nEnter length, breadth and height of 3D plastic box:");
        double l1 = sc.nextDouble();
        double b1 = sc.nextDouble();
        double h1 = sc.nextDouble();

        ThreeD box = new ThreeD(l1, b1, h1);
        System.out.println("Cost of 3D plastic box = Rs " + box.costOfBox());
    }
}