import java.util.Scanner;

public class CinemaShow
{
    private String title;
    private int seatsAvailable;
    private final int capacity;
    private static int totalBooked = 0;

    public CinemaShow(String title, int capacity)
    {
        this.title = title;
        this.capacity = capacity;
        this.seatsAvailable = capacity;
    }

    public CinemaShow(String title)
    {
        this(title, 100);
    }

    public boolean book(int n)
    {
        if (n <= seatsAvailable)
        {
            seatsAvailable = seatsAvailable - n;
            totalBooked = totalBooked + n;
            return true;
        }

        return false;
    }

    public void cancel(int n)
    {
        seatsAvailable = seatsAvailable + n;

        if (seatsAvailable > capacity)
        {
            seatsAvailable = capacity;
        }
    }

    public int getSeatsAvailable()
    {
        return seatsAvailable;
    }

    public static int getTotalBooked()
    {
        return totalBooked;
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Movie Title : ");
        String title = scanner.nextLine();

        System.out.print("Enter Total Capacity : ");
        int capacity = scanner.nextInt();

        CinemaShow show = new CinemaShow(title, capacity);

        int choice;

        do
        {
            System.out.println("\n===== CINEMA MENU =====");
            System.out.println("1. Book Seats");
            System.out.println("2. Cancel Seats");
            System.out.println("3. Show Available Seats");
            System.out.println("4. Show Total Booked Seats");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice : ");
            choice = scanner.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter Number of Seats to Book : ");
                    int bookSeats = scanner.nextInt();

                    if (show.book(bookSeats))
                    {
                        System.out.println("Booking Successful");
                    }
                    else
                    {
                        System.out.println("Booking Failed. Not Enough Seats Available.");
                    }

                    break;

                case 2:
                    System.out.print("Enter Number of Seats to Cancel : ");
                    int cancelSeats = scanner.nextInt();
                    show.cancel(cancelSeats);
                    System.out.println("Cancellation Successful");
                    break;

                case 3:
                    System.out.println("Available Seats : " + show.getSeatsAvailable());
                    break;

                case 4:
                    System.out.println("Total Seats Booked : " + CinemaShow.getTotalBooked());
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        scanner.close();
    }
}