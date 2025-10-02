package labcodeinspection;

import java.util.Locale;
import java.util.logging.Logger;

public class Email {

    private static final Logger LOGGER = Logger.getLogger(Email.class.getName());

    private final String firstName;
    private final String lastName;
    private String password;
    private String department;
    private static final int PASSWORD_LENGTH = 8;
    private String userEmail;

    public Email(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void showInfo() {
        displayMessage("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName);
        displayMessage("DEPARTMENT= " + department + "\nEMAIL= " + userEmail + "\nPASSWORD= " + password);
    }
    
    private void displayMessage(final String message) {
        LOGGER.info(message);
    }

    public void setDepartment(final int depChoice) {
        switch (depChoice) {
            case 1:
                this.department = "sales";
                break;
            case 2:
                this.department = "dev";
                break;
            case 3:
                this.department = "acct";
                break;
            default:
                this.department = "general";
                break;
        }
    }

    private String randomPassword(final int length) {
        final String set = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
        final char[] passwordArray = new char[length];
        for (int i = 0; i < length; i++) {
            final int rand = (int) (Math.random() * set.length());
            passwordArray[i] = set.charAt(rand);
        }
        return new String(passwordArray);
    }

    public void generateEmail() {
        this.password = this.randomPassword(PASSWORD_LENGTH);
        this.userEmail = this.firstName.toLowerCase(Locale.US) + this.lastName.toLowerCase(Locale.US) 
                    + "@" + this.department + ".espol.edu.ec";
    }
}
