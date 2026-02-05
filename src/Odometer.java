public class Odometer {

    private double totalMilesTravelled;
    private double tripStartMileage;

    public double getTotalMilesTravelled() {
        return totalMilesTravelled;
    }

    public Odometer() {
        totalMilesTravelled = 0;
    }

    public Odometer(double startMileage) {
        totalMilesTravelled = startMileage;
    }


    public void resetTrip(){
        tripStartMileage = totalMilesTravelled;
    }

    public double getTripMileage(){
        return totalMilesTravelled - tripStartMileage;
    }

    public void addMileage(double miles) {
        totalMilesTravelled += miles;
    }

}
