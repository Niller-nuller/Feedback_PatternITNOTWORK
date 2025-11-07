public class LogIns extends Register {
//    String username;
//    String password;
//    public LogIns(String Username, String Password) {
//        this.username = Username;
//        this.password = Password;
//    }

    public static void call() {

        int attempts = 3;

        while (attempts > 0) {
            System.out.println("\nBrugernavn: ");
            String inputUser = in.nextLine();

            System.out.println("\nAdgangskode: ");
            String inputPass = in.nextLine();

            LogIns foundUser;
            for (UserCreation u : users) {
                if (u.username.equals(inputUser) && u.password.equals(inputPass)) {
                    break;
                }
            }
            if (foundUser instanceof adminUser) {
                if (foundUser.admin) {
                    System.out.println("\n Login succesfuldt som ADMIN!");
                    admiMenu();
                } else {
                    System.out.println("\n Login succesfuldt som BRUGER!");
                    userMenu(foundUser);
                }
                return;
            }else {
                attempts--;
                System.out.println(" Forkert brugernavn eller adgangskode prøv igen");
            }
        }
        System.out.println("\n For mange login forsøg, adgang benægtet");
    }
}