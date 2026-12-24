package Elevator;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/** Run main. Each check prints PASS, FAIL or CRASH; one crash does not stop the rest. */
public class ElevatorTest {

    interface Check { void run() throws Exception; }

    static int passed = 0, total = 0;

    public static void main(String[] args) {
        // One lift
        test("1. new lift starts on floor 0, IDLE", () -> {
            Elevator e = new Elevator();
            equal("floor", 0, e.getCurrentFloor());
            equal("direction", Direction.IDLE, e.getDirection());
        });
        test("2. lift on 2 goes to 5, stops once, then IDLE", () -> {
            Elevator e = lift(2, Direction.IDLE);
            e.addRequest(new Request(5, RequestType.DESTINATION));
            equal("stops", List.of(5), stops(e));
            equal("floor", 5, e.getCurrentFloor());
            equal("direction", Direction.IDLE, e.getDirection());
        });
        test("3. lift on 2 with 5 then 4 pressed stops at 4 first", () -> {
            Elevator e = lift(2, Direction.IDLE);
            e.addRequest(new Request(5, RequestType.DESTINATION));
            e.addRequest(new Request(4, RequestType.DESTINATION));
            equal("stops", List.of(4, 5), stops(e));
        });
        test("4. going UP to 9, skips a DOWN call on 4, gets it on the way back", () -> {
            Elevator e = lift(2, Direction.UP);
            e.addRequest(new Request(9, RequestType.DESTINATION));
            e.addRequest(new Request(4, RequestType.PICKUP_DOWN));
            equal("stops", List.of(9, 4), stops(e));
        });
        test("5. same floor pressed twice is stored once", () -> {
            Elevator e = lift(0, Direction.IDLE);
            e.addRequest(new Request(3, RequestType.DESTINATION));
            e.addRequest(new Request(3, RequestType.DESTINATION));
            equal("requests stored", 1, e.requests.size());
        });
        test("6. 4-up and 4-down are two different requests", () -> {
            Elevator e = lift(0, Direction.IDLE);
            e.addRequest(new Request(4, RequestType.PICKUP_UP));
            e.addRequest(new Request(4, RequestType.PICKUP_DOWN));
            equal("requests stored", 2, e.requests.size());
        });

        // Choosing a lift: someone on floor 4 presses DOWN (cases A to D)
        test("7A. all IDLE on 9, 5, 0: lift 2", () -> equal("lift", 2,
                chosen(lift(9, Direction.IDLE), lift(5, Direction.IDLE), lift(0, Direction.IDLE))));
        test("7B. 5 UP, 7 DOWN, 0 IDLE: lift 2", () -> equal("lift", 2,
                chosen(lift(5, Direction.UP), lift(7, Direction.DOWN), lift(0, Direction.IDLE))));
        test("7C. 3 DOWN has already passed, 9 IDLE, 8 UP: lift 2", () -> equal("lift", 2,
                chosen(lift(3, Direction.DOWN), lift(9, Direction.IDLE), lift(8, Direction.UP))));
        test("7D. no good match: somebody is still sent", () -> {
            int n = chosen(lift(5, Direction.UP), lift(3, Direction.DOWN), lift(2, Direction.UP));
            equal("a lift was chosen", true, n >= 1);
        });

        // Bad input
        test("8. hallway floors -1 and 10 are rejected with an exception", () -> {
            for (int floor : new int[]{-1, 10}) {
                boolean threw = false;
                try {
                    new ElevatorController().requestElevator(floor, RequestType.PICKUP_UP);
                } catch (RuntimeException ex) {
                    threw = true;
                }
                equal("floor " + floor + " threw", true, threw);
            }
        });

        // TODO (you): someone inside lift 2 presses 7, through the controller
        // TODO (you): two failure cases of your own

        System.out.println("\n" + passed + " of " + total + " passed");
    }

    // ---- helpers ----

    static Elevator lift(int floor, Direction direction) {
        Elevator e = new Elevator();
        e.setCurrentFloor(floor);
        e.setDirection(direction);
        return e;
    }

    /** Steps the lift until it has no requests; returns the floors it stopped at, in order. */
    static List<Integer> stops(Elevator e) {
        List<Integer> stops = new ArrayList<>();
        for (int i = 0; i < 50 && !e.requests.isEmpty(); i++) {
            int before = e.requests.size();
            e.step();
            if (e.requests.size() < before) stops.add(e.getCurrentFloor());
        }
        if (!e.requests.isEmpty())
            throw new AssertionError("still has requests after 50 steps, on floor " + e.getCurrentFloor());
        return stops;
    }

    /** Presses DOWN on floor 4 and returns which lift (1 to 3) got the request, or 0 for none. */
    static int chosen(Elevator... lifts) throws Exception {
        ElevatorController c = new ElevatorController();
        Field f = ElevatorController.class.getDeclaredField("elevators");
        f.setAccessible(true);
        f.set(c, lifts);
        c.requestElevator(4, RequestType.PICKUP_DOWN);
        for (int i = 0; i < lifts.length; i++) if (!lifts[i].requests.isEmpty()) return i + 1;
        return 0;
    }

    static void equal(String what, Object expected, Object actual) {
        if (!expected.equals(actual))
            throw new AssertionError(what + ": expected " + expected + ", got " + actual);
    }

    static void test(String name, Check check) {
        total++;
        try {
            check.run();
            passed++;
            System.out.println("PASS   " + name);
        } catch (AssertionError e) {
            System.out.println("FAIL   " + name + "\n         " + e.getMessage());
        } catch (Exception e) {
            StackTraceElement at = e.getStackTrace().length > 0 ? e.getStackTrace()[0] : null;
            System.out.println("CRASH  " + name + "\n         " + e.getClass().getSimpleName() + " at " + at);
        }
    }
}
