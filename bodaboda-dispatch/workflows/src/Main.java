package bodasystem;

import bodasystem.gui.MainWindow;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.GraphicsEnvironment;

/**
 * Entry point. Opens the GUI by default; pass --console for a text demo
 * (also used automatically when no display is available).
 */
public class Main {
    public static void main(String[] args) {
        boolean console = false;
        for (String a : args) {
            if (a.equals("--console")) {
                console = true;
            }
        }
        if (console || GraphicsEnvironment.isHeadless()) {
            runConsoleDemo();
            return;
        }
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // fall back to the default look and feel
            }
            new MainWindow(new DispatchService()).setVisible(true);
        });
    }

    /** Walks through one full trip and two rejected actions. */
    static void runConsoleDemo() {
        DispatchService service = new DispatchService();
        service.loadSampleData();
        Rider aisha = service.getRiders().get(0);
        Rider brian = service.getRiders().get(1);
        BodaRider moses = service.getBodaRiders().get(0);

        System.out.println("== Normal trip ==");
        Trip trip = service.requestTrip(aisha, 6, new NormalFare());
        System.out.println(trip.getTripId() + " " + trip.getStatus() + " fare " + Money.format(trip.getFare()));
        trip.assignRider(moses);
        System.out.println(trip.getStatus() + ", " + moses.getName() + " available: " + moses.isAvailable());
        trip.startTrip();
        System.out.println(trip.getStatus());
        trip.completeTrip(trip.getFare());
        System.out.println(trip.getStatus() + ", paid " + trip.isPaid() + ", wallet "
                + Money.format(aisha.getWallet()) + ", " + moses.getName() + " available: " + moses.isAvailable());

        System.out.println("\n== Same distance, different fare types ==");
        FareCalculator[] types = {new NormalFare(), new NightFare()};
        for (FareCalculator calc : types) {
            System.out.println(calc.getName() + " for 6 km: " + Money.format(calc.calcFare(6)));
        }

        System.out.println("\n== Rule checks ==");
        Trip poor = service.requestTrip(brian, 6, new NightFare());
        poor.assignRider(moses);
        poor.startTrip();
        try {
            poor.completeTrip(poor.getFare());
        } catch (IllegalStateException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
        try {
            poor.completeTrip(poor.getFare() + 500);
        } catch (IllegalArgumentException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
    }
}

