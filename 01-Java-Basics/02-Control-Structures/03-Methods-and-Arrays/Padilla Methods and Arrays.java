import java.util.Scanner;

public class Padilla {
    
    public static double getBaseFare(double km) {
     if (km <= 4) {
         return 13.0;
    } else {
        return 13.0 + (km - 4) * 1.80;
    }
}
    public static double getDiscountFare(double baseFare, char type) {
        type = Character.toUpperCase(type);
        
        if (type == 'S'|| type == 'C' || type == 'P') {
        
            return baseFare * 0.80;
        }
        
        return baseFare; 
    }
    
    public static String getTypeName(char type) {
        type  = Character.toUpperCase(type);
        if (type == 'S') {
            return "Student";
        } else if (type == 'C') {
            return "Senior Citizen";
        } else if (type == 'P') {
            return "PWD";
        } else {
            return "Regular";
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int passengers = sc.nextInt();
        double totalFare = 0.0;
        
        for (int i = 1; i <= passengers; i++) {
            char type = sc.next().charAt(0);
            double km = sc.nextDouble();
            
            double baseFare = getBaseFare(km);
            double fare = getDiscountFare(baseFare, type);
            
            totalFare += fare;
            
            System.out.printf(
                "Passenger %d: %s, %.1f km, P%.2f%n",
                i,
                getTypeName(type),
                km,
                fare
            );
        }
        System.out.printf("Total Fare: P%.2f%n", totalFare);
        
        sc.close();
    }
}