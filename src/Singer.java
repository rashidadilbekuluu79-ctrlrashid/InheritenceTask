public class Singer extends Pearson {
    private String bandName;

    public Singer(String bandName) {
        this.bandName = bandName;
    }

    public Singer(String name, String designation, String bandName) {
        super(name, designation);
        this.bandName = bandName;
    }

    public String getBandName() {
        return bandName;
    }

    public void setBandName(String bandName) {
        this.bandName = bandName;
    }

    public void singing() {
        System.out.println(getName() + " Поет в группе " + bandName);
    }

    public void playGuitar() {
        System.out.println(getName() + " Умеет играть на гитаре");
    }

    @Override
    public String toString() {
        return "   Singer   " +
                "\nbandName='" + bandName +
                '\n' + super.toString();
    }
}
