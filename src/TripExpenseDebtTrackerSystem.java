import java.util.ArrayList;
import java.util.List;

public class TripExpenseDebtTrackerSystem {
    public static void main(String[] args) {
        // Trip Members
        TripMember pranaav = new TripMember("Pranaav", "8883402229");
        TripMember prasanth = new TripMember("Prasanth", "9360748822");
        TripMember nithesh = new TripMember("Nithesh", "6379341112");
        TripMember rahul = new TripMember("Rahul", "7418062694");
        TripMember soundaryan = new TripMember("Soundaryan", "9578804117");

        // List of Trip Members
        List<TripMember> tripMembers = new ArrayList<>();
        tripMembers.add(pranaav);
        tripMembers.add(prasanth);
        tripMembers.add(nithesh);
        tripMembers.add(rahul);
        tripMembers.add(soundaryan);

        // Friends Updating List
        pranaav.updateFriendsList(tripMembers);
        prasanth.updateFriendsList(tripMembers);
        rahul.updateFriendsList(tripMembers);
        soundaryan.updateFriendsList(tripMembers);
        nithesh.updateFriendsList(tripMembers);

        // Friends making payment
        pranaav.payForMembers();
        prasanth.payForMembers();
        rahul.payForMembers();
        soundaryan.payForMembers();
        nithesh.payForMembers();
        pranaav.payYourSelf();

        // End of the trip
        pranaav.displayPaymentDetailsAtEndOfTheTrip();
        pranaav.calculateTotalExpense();

        prasanth.displayPaymentDetailsAtEndOfTheTrip();
        prasanth.calculateTotalExpense();

        rahul.displayPaymentDetailsAtEndOfTheTrip();
        rahul.calculateTotalExpense();

        soundaryan.displayPaymentDetailsAtEndOfTheTrip();
        soundaryan.calculateTotalExpense();

        nithesh.displayPaymentDetailsAtEndOfTheTrip();
        nithesh.calculateTotalExpense();
    }
}
