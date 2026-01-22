public class BookingDetails {

    void bookingDetails() {

        FlightBooking booking = new FlightBooking();
        booking.setPassengerName("Sandu Catalin");
        booking.setDestination("Chisinau");
        booking.setAirline("Wizzair");
        booking.setSeatClass("First Class");
        booking.setLuggage(true);


        System.out.println("Passenger: " + booking.getPassengerName());
        System.out.println("Destination: " + booking.getDestination());
        System.out.println("Airline: " + booking.getAirline());
        System.out.println("Seat class: " + booking.getSeatClass());
        System.out.println("Luggage: " + booking.getLuggage());
    }
}
