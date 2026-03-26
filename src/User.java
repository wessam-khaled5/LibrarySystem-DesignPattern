public class User {

    private String name;
    private boolean isMember;

    public User(String name, boolean isMember) {
        this.name = name;
        this.isMember = isMember;
    }

    public boolean isMember() {
        return isMember;
    }

    public String getName() {
        return name;
    }
}