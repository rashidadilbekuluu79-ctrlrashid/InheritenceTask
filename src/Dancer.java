public class Dancer extends Pearson {
    public String groupName;

    public Dancer(String groupName) {
        this.groupName = groupName;
    }

    public Dancer(String name, String designation, String groupName) {
        super(name, designation);
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void dancing() {
        System.out.println(getName() + " Танцует в группе " + groupName);
    }

    @Override
    public String toString() {
        return "  Dancer  " +
                "\ngroupName='" + groupName +
                '\n' + super.toString();
    }
}
