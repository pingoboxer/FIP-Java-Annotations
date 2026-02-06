import Annotations.EnhancementRequest;
import Annotations.LoggerService;
import Annotations.PaymentService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Get the Class object of PaymentService
        Class<PaymentService> classy = PaymentService.class;

        // Get the Class object of LoggerService
        Class<LoggerService> cla = LoggerService.class;

        // Check if the PaymentService class has the EnhancementRequest annotation
        if (classy.isAnnotationPresent(EnhancementRequest.class)) {

            // Retrieve the EnhancementRequest annotation from the PaymentService class
            EnhancementRequest enhancementRequest = classy.getAnnotation(EnhancementRequest.class);

            // Print the annotation values
            System.out.println("ID: " + enhancementRequest.id());              // Prints the enhancement ID
            System.out.println("Synopsis: " + enhancementRequest.synopsis());  // Prints the synopsis
            System.out.println("Engineer: " + enhancementRequest.engineer());  // Prints the engineer (or default value)
            System.out.println("Date: " + enhancementRequest.date());          // Prints the date (or default value)
        } else {
            // Runs if the annotation is not present on the PaymentService class
            System.out.println("No EnhancementRequest annotation found.");
        }

        // Check if the LoggerService class has the EnhancementRequest annotation
        if (cla.isAnnotationPresent(EnhancementRequest.class)) {

            // Retrieve the EnhancementRequest annotation from the LoggerService class
            EnhancementRequest er = cla.getAnnotation(EnhancementRequest.class);

            // Print the annotation values
            System.out.println("\nID: " + er.id());              // Prints the enhancement ID
            System.out.println("Synopsis: " + er.synopsis());    // Prints the synopsis
            System.out.println("Engineer: " + er.engineer());    // Prints the engineer (or default value)
            System.out.println("Date: " + er.date());            // Prints the date (or default value)
        } else {
            // Runs if the annotation is not present on the LoggerService class
            System.out.println("No EnhancementRequest annotation found.");
        }
    }
}