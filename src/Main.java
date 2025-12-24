public class Main {
    public static void main(String[] args) {
        Programmer programmer = new Programmer("Азамат", "Программист", "МБАНК");
        Dancer dancer = new Dancer("Айпери", "Танцор", "Улыбка");
        Singer singer = new Singer("Мирбек", "Певец", "Amanat");

        System.out.println(programmer);
        programmer.learn();
        programmer.walk();
        programmer.eat();
        programmer.coding();

        System.out.println(dancer);
        dancer.learn();
        dancer.walk();
        dancer.eat();
        dancer.dancing();

        System.out.println(singer);
        singer.learn();
        singer.walk();
        singer.eat();
        singer.singing();
        singer.playGuitar();

    }
}