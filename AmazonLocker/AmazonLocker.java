package AmazonLocker;

public class AmazonLocker {

    /*
    "Design a locker system like Amazon Locker. Delivery drivers deposit packages, and customers pick them up using a code."


    Requirements:
    1.There is a Locker with a fix size of compartment defined at the start
    2.Compartment with 3 different sizes small medium and large.
    3.A package is deposited and a code is generated. The driver just chooses the size and the next one automatically gets assigned to him.
    4.To retrieve the package we can use the same code.
    5.If a wrong code is entered then it returns back an error saying Wrong code entered.
    6.If a package is truing to be deposisted but there could be no compartments left to deposit the package
    7.A package code is valid only for 7 day further on a staff would pick up the package.


    Out of scope:
    - Sending of SMS etc
    - Concurrent games

    Entities:
    - Locker A locker holds compartment of n size we define
    - Comparment SMALL MEDIUM LARGE
    - Driver A Person interface that deposits in the compartment
    - Customer A Person interface that deposits in the compartment
    - PACKAGE A package belonging to driver to deposit and customer to pick up
    - Code A code generated during driver deposit consist of code and 7 day expiry
    - Staff A Person interface  who gets a list of expired locker codes for him to pickup
     */

    // Test code written by Claude
    public static void main(String[] args) throws Exception {
        // 1. Deposit, then pick up
        Locker locker = newLocker();
        String code = locker.addPackage(new Parcel(Size.SMALL, "One Piece"));
        check("code has 6 digits", code.matches("\\d{6}"));
        check("pickup returns the right parcel", locker.getParcel(code).getContent().equals("One Piece"));

        // 2. Invalid codes
        checkFails("same code twice is rejected", () -> locker.getParcel(code));
        checkFails("wrong code is rejected", () -> locker.getParcel("wrong"));

        // 3. Full locker: newLocker() has one compartment of each size
        String naruto = locker.addPackage(new Parcel(Size.SMALL, "Naruto"));
        checkFails("deposit is rejected when small is full", () -> locker.addPackage(new Parcel(Size.SMALL, "Bleach")));
        check("medium still works when small is full", locker.addPackage(new Parcel(Size.MEDIUM, "Lamp")) != null);
        check("failed deposit did not affect the first parcel", locker.getParcel(naruto).getContent().equals("Naruto"));
        check("slot can be reused after pickup", locker.addPackage(new Parcel(Size.SMALL, "Bleach")) != null);

        // 4. Expired parcels
        Locker expired = newLocker();
        String oldCode = expired.addPackage(new Parcel(Size.SMALL, "Old book"));
        expired.addPackage(new Parcel(Size.MEDIUM, "Old lamp"));
        check("staff list is empty before expiry", expired.getExpiredParcel().isEmpty());
        expireAll(expired);
        checkFails("expired code is rejected", () -> expired.getParcel(oldCode));
        checkFails("slot stays occupied until staff collect", () -> expired.addPackage(new Parcel(Size.SMALL, "New")));
        check("staff collect both expired parcels", expired.getExpiredParcel().size() == 2);
        check("second staff collection is empty", expired.getExpiredParcel().isEmpty());
        check("slot can be reused after staff collect", expired.addPackage(new Parcel(Size.SMALL, "New")) != null);
    }

    private static Locker newLocker() {
        return new Locker(new Compartment[]{
                new Compartment(Size.SMALL), new Compartment(Size.MEDIUM), new Compartment(Size.LARGE)});
    }

    private interface Action {
        void run() throws Exception;
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + name);
    }

    private static void checkFails(String name, Action action) {
        try {
            action.run();
            check(name + " (nothing was thrown)", false);
        } catch (Exception e) {
            check(name + " -> " + e.getMessage(), true);
        }
    }

    // Uses reflection to backdate tokens, because Locker hardcodes 7 days.
    // Passing a Duration into Locker would remove the need for this.
    private static void expireAll(Locker locker) throws Exception {
        java.lang.reflect.Field mapField = Locker.class.getDeclaredField("accessTokenMap");
        mapField.setAccessible(true);
        java.lang.reflect.Field expiration = AccessToken.class.getDeclaredField("expiration");
        expiration.setAccessible(true);
        for (Object token : ((java.util.Map<?, ?>) mapField.get(locker)).values()) {
            expiration.set(token, java.time.Instant.now().minusSeconds(60));
        }
    }
}
