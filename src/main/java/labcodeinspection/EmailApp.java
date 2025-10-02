package labcodeinspection;

import java.util.Scanner;
import java.util.logging.Logger;

public final class EmailApp {

    private static final Logger LOGGER = Logger.getLogger(EmailApp.class.getName());
    private EmailApp() {
        throw new IllegalStateException("Utility class");
    }

    public static void main(final String[] args) {
        try (Scanner scannerInput = new Scanner(System.in)) {

            LOGGER.info("Enter your first name: ");
            final String firstName = scannerInput.nextLine();

            LOGGER.info("Enter your last name: ");
            final String lastName = scannerInput.nextLine();

            LOGGER.info("\nDEPARTMENT CODE\n1. for sales\n2. for Development\n3. for accounting\nEnter code: ");
            final int departmentChoice = scannerInput.nextInt();

            final Email email = new Email(firstName, lastName);
            email.setDepartment(departmentChoice);
            email.generateEmail();
            email.showInfo();
        }
    }
}
