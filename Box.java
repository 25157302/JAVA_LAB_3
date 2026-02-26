import java.util.Scanner;

// Base class
class Plate {
    double length, width;

    Plate(Scanner sc) {
        System.out.print("Enter length of plate: ");
        length = sc.nextDouble();

        System.out.print("Enter width of plate: ");
        width = sc.nextDouble();

        System.out.println("Plate constructor executed");
    }

    void display() {
        System.out.println("Plate -> Length: " + length + ", Width: " + width);
    }
}

// Derived class (inherits Plate)
public class Box extends Plate {
    double height;

    Box(Scanner sc) {
        super(sc); // calls Plate constructor first
        System.out.print("Enter height of box: ");
        height = sc.nextDouble();

        System.out.println("Box constructor executed");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Box -> Height: " + height);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating WoodBox object triggers ALL constructors (Plate -> Box -> WoodBox)
        WoodBox wb = new WoodBox(sc);

        System.out.println("\n--- Displaying Dimensions ---");
        wb.display();
    }
}

// Most-derived class (inherits Box)
class WoodBox extends Box {
    double thick;

    WoodBox(Scanner sc) {
        super(sc); // calls Box -> Plate constructors
        System.out.print("Enter thickness of wood box: ");
        thick = sc.nextDouble();

        System.out.println("WoodBox constructor executed");
    }

    @Override
    void display() {
        super.display();
        System.out.println("WoodBox -> Thickness: " + thick);
    }
}