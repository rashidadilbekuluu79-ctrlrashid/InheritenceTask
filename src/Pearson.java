public class Pearson {
    private String name;
    private String designation;

    public Pearson() {
    }

    public Pearson(String name, String designation) {
        this.name = name;
        this.designation = designation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void learn() {
        System.out.println(name + " Учиться");

    }

    public void walk() {
        System.out.println(name + " Гуляет.");
    }

    public void eat() {
        System.out.println(name + " Есть.");
    }

    @Override
    public String toString() {
        return "name='" + name +
                "\ndesignation='" + designation +
                '\n';
    }
}
