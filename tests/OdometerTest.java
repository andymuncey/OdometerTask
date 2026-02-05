import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OdometerTest {

    private Odometer odometer;

    @BeforeEach
    void setUp() {
        odometer = new Odometer();
    }

    @Test
    void defaultConstructor_startsAtZero() {
        assertEquals(0.0, odometer.getTotalMilesTravelled());
    }

    @Test
    void parameterisedConstructor_setsInitialMileage() {
        Odometer odo = new Odometer(100.5);
        assertEquals(100.5, odo.getTotalMilesTravelled());
    }

    @Test
    void addMileage_increasesTotal() {
        odometer.addMileage(10);
        odometer.addMileage(5);

        assertEquals(15.0, odometer.getTotalMilesTravelled());
    }

    @Test
    void resetTrip_setsTripStartToCurrentMileage() {
        odometer.addMileage(50);
        odometer.resetTrip();
        odometer.addMileage(20);

        assertEquals(20.0, odometer.getTripMileage());
    }

    @Test
    void getTripMileage_withoutReset_isTotalMileage() {
        odometer.addMileage(30);
        odometer.addMileage(10);
        assertEquals(40.0, odometer.getTripMileage());
    }

    @Test
    void multipleTripResets_workCorrectly() {
        odometer.addMileage(100);
        odometer.resetTrip();
        odometer.addMileage(25);

        assertEquals(25.0, odometer.getTripMileage());

        odometer.resetTrip();
        odometer.addMileage(10);

        assertEquals(10.0, odometer.getTripMileage());
    }

    @Test
    void addingZeroMileage_doesNotChangeTotal() {
        odometer.addMileage(0);
        assertEquals(0.0, odometer.getTotalMilesTravelled());
    }


}