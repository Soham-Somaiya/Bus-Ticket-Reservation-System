package busreservation.main;

import busreservation.ui.BusReservationGUI;

public class BusReservationApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new BusReservationGUI().setVisible(true));
    }
}
