class Fruit {
    void show() {
        System.out.println("This is the show() function of Fruit class");
    }

    public static void main(String[] args) {

        Fruit f = new Fruit();
        Banana b = new Banana();
        Cherry c = new Cherry();

        System.out.println("Calling show() of Fruit class:");
        f.show();

        System.out.println("Calling show() of Banana class:");
        b.show();

        System.out.println("Calling show() of Cherry class:");
        c.show();
    }
}

class Banana extends Fruit {
    void show() {
        System.out.println("This is the show() function of Banana class");
    }
}

class Cherry extends Fruit {
    void show() {
        System.out.println("This is the show() function of Cherry class");
    }
}