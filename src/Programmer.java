public class Programmer extends Pearson {
    private String companyName;

    public Programmer(String companyName) {
        this.companyName = companyName;
    }

    public Programmer(String name, String designation, String companyName) {
        super(name, designation);
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void coding() {
        System.out.println(getName() + " пишет код в компании " + companyName);
    }

    @Override
    public String toString() {
        return "  Programmer  " +
                "\ncompanyName='" + companyName +
                '\n' + super.toString();
    }
}
