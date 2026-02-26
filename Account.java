import java.util.Scanner;

class Account {
    int acc_no;
    double balance;

    void input(Scanner sc) {
        System.out.print("Enter Account Number: ");
        acc_no = sc.nextInt();

        System.out.print("Enter Balance: ");
        balance = sc.nextDouble();
    }

    void disp() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array of 3 persons
        Person p[] = new Person[3];

        System.out.println("Enter details of three persons:");

        for (int i = 0; i < 3; i++) {
            System.out.println("\nPerson " + (i + 1) + " details:");
            p[i] = new Person();
            p[i].input(sc);
        }

        System.out.println("\nDisplaying details of three persons:");

        for (int i = 0; i < 3; i++) {
            System.out.println("\nPerson " + (i + 1) + ":");
            p[i].disp();
        }

        sc.close();
    }
}

class Person extends Account {
    String name;
    long aadhar_no;

    void input(Scanner sc) {
        super.input(sc);

        sc.nextLine();   // clear buffer
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Aadhar Number: ");
        aadhar_no = sc.nextLong();
    }

    // overriding disp()
    void disp() {
        super.disp();
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadhar_no);
    }
}