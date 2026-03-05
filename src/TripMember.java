import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


public class TripMember {
    String name;
    String mobileNumber;
    int myExpense;
    int paidForFriends;
    int paidByFriends;
    int totalExpense;
    int totalToGive;
    int totalToGet;
    List<TripMember> friendsList;
    Map<String, Integer> amountToPayOrToReturn = new HashMap<>();

    Scanner sc = new Scanner(System.in);

    TripMember(String name, String mobileNumber) {
        this.name = name;
        this.mobileNumber = mobileNumber;
    }

    public void updateFriendsList(List<TripMember> tripMembers) {
        this.friendsList = tripMembers;
        for(TripMember friend : tripMembers) {
            if(!friend.name.equals(this.name)){
                amountToPayOrToReturn.put(friend.name, 0);
            }
        }
    }

    public void payForMembers() {
        System.out.print(name + " Paying for the event: ");
        String event = sc.nextLine();
//        System.out.println(event + ": ");
        for(TripMember friend : friendsList) {
            if(!friend.name.equals(this.name)){
                System.out.print(friend.name);
                System.out.print(": Do you like to pay: [yes-1/no-0] - ");
                int answer = sc.nextInt();
                if(answer == 1){
                    System.out.print("Enter amount to pay: ");
                    int amount = sc.nextInt();
                    amountToPayOrToReturn.put(friend.name, amountToPayOrToReturn.getOrDefault(friend.name, 0) + amount);
                    updatePaymentOfAFriend(friend, (amount * (-1)), this.name);
                    paidForFriends += amount;
                }
            }
            System.out.println();
        }
        System.out.print("Are you spending for yourself: [yes-1/no-0] - ");
        int answer = sc.nextInt();
        if(answer == 1){
            System.out.print("Enter amount spent: ");
            int amount = sc.nextInt();
            myExpense += amount;
        }
        System.out.println();
    }

    public void updatePaymentOfAFriend(TripMember tripMember, int amount, String superName) {
        tripMember.amountToPayOrToReturn.put(superName, tripMember.amountToPayOrToReturn.get(superName) + amount);
        tripMember.paidByFriends += amount;
    }

    public void displayPaymentDetailsAtEndOfTheTrip(){
        for(TripMember tripMember : friendsList){
            if(!tripMember.name.equals(this.name)){
                int amount = amountToPayOrToReturn.get(tripMember.name);
                if(amount > 0){
                    System.out.println(tripMember.name + ": Get " + amount);
                }else if(amount < 0){
                    System.out.println(tripMember.name + ": Pay " + amount);
                }else{
                    System.out.println(tripMember.name + ": No Credit/Debit");
                }
            }
        }
    }

    public void payYourSelf(){
        System.out.print(name + " Pay yourself for: ");
        String event = sc.nextLine();
        System.out.println();
        System.out.print("Enter amount to pay: ");
        int amount = sc.nextInt();
        myExpense += amount;
    }

    public void calculateTotalExpense(){
        System.out.println("My Expense: " + myExpense);
        System.out.println("Paid By  Friends: " + (-paidByFriends));
        System.out.println("Paid For Friends: " + paidForFriends);
        totalExpense = myExpense + ((-1) * paidByFriends);
        System.out.println(name + " spent: " + totalExpense + "\n");
        System.out.print("Totally to ");
        int giveOrGet = paidForFriends + paidByFriends;
        if(giveOrGet > 0){
            totalToGet = giveOrGet;
            System.out.println("Get: " + totalToGet);
        }else if(giveOrGet < 0){
            totalToGive = giveOrGet;
            System.out.println("Give: " + totalToGive);
        }else{
            totalToGet = 0;
            totalToGive = 0;
            System.out.println("Nothing to give or get");
        }
        System.out.println();
    }

}
