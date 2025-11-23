package customexeptions;

public class VoteEligibilityChecking {
    public static void main(String[] args) throws VoteException {
        int age = 15;
        checkIfAllowedToVote(age);
    }

    private static void checkIfAllowedToVote(int age) throws VoteException {
        if (age < 18) {
            throw new VoteException("You are not eligible for voting");
        }
    }
}
