public class Main {

    public static void main(String[] args) {

        Odometer odometer = new Odometer();
        odometer.addMileage(2.25);

        odometer.resetTrip();

        odometer.addMileage(17.75);

        System.out.println("Total miles: " + odometer.getTotalMilesTravelled()); //20.0
        System.out.println("Trip miles: " + odometer.getTripMileage()); //17.75


    }

}
