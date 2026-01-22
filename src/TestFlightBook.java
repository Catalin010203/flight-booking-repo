import java.util.Scanner;

public class TestFlightBook {
    public static void main(String[] args) {

        BookingDetails showDetails = new BookingDetails();
        showDetails.bookingDetails();

        FlightBooking booking = new FlightBooking();
        Scanner input = new Scanner(System.in);

        System.out.println("\nIntroduce your name: ");
        String name = input.nextLine();
        booking.setPassengerName(name);

        System.out.println("\nIntroduce your destination!");
        System.out.println("1.Paris");
        System.out.println("2.Roma");
        System.out.println("3.London");
        System.out.println("4.Barcelona");

        int alegere = input.nextInt();

        switch(alegere){
            case 1:
                booking.setDestination("Paris");

            case 2:
                booking.setDestination("Roma");

            case 3:
                booking.setDestination("London");

            case 4:
                booking.setDestination("Barcelona");

        }

        System.out.println("\nChoose your Airline Company!");
        System.out.println("1.Wizzair");
        System.out.println("2.Ryanair");
        System.out.println("3.TurkishAirlines");
        System.out.println("4.Hisky");

        int company =  input.nextInt();

        switch(company){
            case 1:
                booking.setAirline("Wizzair");
                break;

            case 2:
                booking.setAirline("Ryanair");
                break;

            case 3:
                booking.setAirline("TurkishAirlines");
                break;

            case 4:
                booking.setAirline("HiSky");
                break;

        }


        System.out.println("\nDo you have luggage?");
        System.out.println("1.Yes");
        System.out.println("2.No");
        int luggage = input.nextInt();

        switch(luggage){
            case 1:
                booking.setLuggage(true);
                break;

            case 2:
                booking.setLuggage(false);
                break;

        }

        System.out.println("\nChoose your Seat class!");
        System.out.println("1.Economy");
        System.out.println("2.Business");
        int seatClass =  input.nextInt();

        switch(seatClass){
            case 1:
                booking.setSeatClass("Economy");
                break;
            case 2:
                booking.setSeatClass("Business");
                break;
        }

        System.out.println("The booking: \n" + "Name: " + booking.getPassengerName() + "\nDestination: " + booking.getDestination() +
                "\nAirline: " +  booking.getAirline() + "\nLuggage: " + booking.getLuggage() + "\nSeat Class: " + booking.getSeatClass());





    }


}
