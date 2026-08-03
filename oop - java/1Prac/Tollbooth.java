public class Tollbooth {
    public static void main(String[] args) {
        enum type
        {
            bike,car,truck;
        }
        System.out.println("Welcome to Tollbooth");
        String choice;
        int total;
        total = 0;
        int bikecount = 0;
        int carcount = 0;
        int truckcount = 0;

        while(true)
        {
            System.out.println("Please insert coin");
            System.out.println("1.bike");
            System.out.println("2.car");
            System.out.println("3. TRUCK");
            System.out.println("4. Exit");
            System.out.println("Enter your vehicle type:");
            choice = System.console().readLine();
            
            switch(choice) {
                case "1" -> bikecount++;

                case "2" -> carcount++;
                    
                case "3" -> truckcount++;
                        
                case "4" ->{
                    System.out.println("Invalid choice");
                    System.exit(total);
                }
            }
            
            total = (bikecount*20) + (carcount*50) + (truckcount*150);
            System.out.println("Total amount : " + total);
            
        }
        
        }
    }

