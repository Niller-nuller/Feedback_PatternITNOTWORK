abstract class UserCreation {
protected String username;
protected String password;

UserCreation(String username, String password) {
    this.username = username;
    this.password = password;
    }
}
class standardUser extends UserCreation{
    standardUser(String username, String password) {
        super(username, password);
    }
}
class adminUser extends UserCreation {
    private final boolean admin;
    adminUser(String username, String password,boolean admin) {
        super(username, password);
        this.admin = admin;
    }
}
