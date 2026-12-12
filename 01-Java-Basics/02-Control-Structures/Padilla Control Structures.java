import java.util.Scanner;

public class Padilla {
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String plateNumber = in.nextLine();
        char type = in.next().charAt(0);
        int hours = in.nextInt();
        
        String vehicle = "";
        double baseRate = 0;
        double extraRate = 0;
        
        switch (type) {
            case 'C':
                vehicle = "Car";
                baseRate = 50;
                extraRate = 20;
                break;
            
            case 'M':
                vehicle = "Motorcycle";
                baseRate = 30;
                extraRate = 10;
                break;
                
            default:
                System.out.println("Invalid vehicle type");
                return;
        }
        
        double parkingFee;
        
        if (hours <= 3) {
            parkingFee = baseRate;
        } else {
            parkingFee = baseRate + ((hours - 3) * extraRate);
        }
        
        double overnightFee = 0;
        
        if (hours > 12) {
            overnightFee = 150;
        }
        
        double total = parkingFee + overnightFee;
        
        System.out.println("Plate Number: " + plateNumber);
        System.out.println("Vehicle: " + vehicle);
        System.out.println("Hours Parked: " + hours);
        System.out.printf("Parking Fee: P%.2f%n", parkingFee);
        System.out.printf("Overnight Fee: P%.2f%n", overnightFee);
        System.out.printf("Total: P%.2f%n", total);
    }
}
