package Talleres.Taller03.view;

import Talleres.Taller03.domain.*;

public class Main {

    public static void main(String[] args) {
        TransportService[] serviceList = new TransportService[] {
                new Taxi("TX-001", 5000.0, 1200.0, 10.5),
                new Boat("BT-001", 15000.0, 2000.0, 8.0, 5000.0),
                new Bus("BS-001", 25, 3000.0),
                new Train("TR-001", 800.0, 15.0, 10000.0),
                new Airplane("AP-001", 150000.0, 5000.0, 18.5),
                new Taxi("TX-002", 4500.0, 1100.0, 5.0),
                new Boat("BT-002", 12000.0, 1800.0, 12.0, 4000.0),
                new Bus("BS-002", 40, 2800.0),
                new Train("TR-002", 850.0, 30.0, 12000.0),
                new Airplane("AP-002", 180000.0, 5500.0, 22.0)
        };

        double totalFare = 0.0;

        for (int i = 0; i < serviceList.length; i++) {
            totalFare = serviceList[i].calculateFare() + totalFare;
        }

        System.out.println("Total fare calculated: " + totalFare);
    }
}