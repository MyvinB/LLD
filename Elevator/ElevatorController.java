package Elevator;

import java.util.LinkedList;
import java.util.Queue;

public class ElevatorController {
    private Elevator[] elevators;

    ElevatorController(){
        this.elevators = new Elevator[3];
        for(int i=0;i<3;i++){
            elevators[i] = new Elevator();
        }
    }


    /*
    Core logic
    1. Keep tow queue one of up and one of down
    2. Let the queue give you back a result showing you the closest lift to you
    3. Return which lift t
     */
    public boolean requestElevator(int floor,RequestType requestType){
        if(floor <0 || floor>9){
            throw new RuntimeException("Not a valid floor");
        }
        Request request = new Request(floor,requestType);
        Elevator elevator = selectBestElevator(request);
        return elevator.addRequest(request);
    }

    public void step() {
        for (Elevator elevator : elevators) {
            elevator.step();
        }
    }


    private Elevator selectBestElevator(Request request){
        Elevator best = null;
        best = findMovingForward(request);
        if(best!=null){
            return best;
        }
        best = findNearestIdle(request);
        if(best!=null){
            return best;
        }
        return findNearest(request.getFloor());
    }


    private Elevator findMovingForward(Request request){
        int floor = request.getFloor();
        Direction direction = request.getRequestType()==RequestType.PICKUP_UP?Direction.UP:Direction.DOWN;
        Elevator nearest = null;
        int minDistance = Integer.MAX_VALUE;
        for(Elevator e:elevators){
            if(!e.getDirection().equals(direction))
                continue;
            else if((e.direction==Direction.UP && e.getCurrentFloor()>floor) || (e.direction==Direction.DOWN && e.getCurrentFloor()<floor)){
                continue;
            }
            int distance = Math.abs(e.getCurrentFloor()-floor);
            if(distance<minDistance){
                minDistance = distance;
                nearest = e;
            }
        }
        return nearest;
    }

    private Elevator findNearestIdle(Request request){
        int floor = request.getFloor();
        Direction direction = request.getRequestType()==RequestType.PICKUP_UP?Direction.UP:Direction.DOWN;
        Elevator nearest = null;
        int minDistance = Integer.MAX_VALUE;
        for(Elevator e:elevators){
            if(e.direction==Direction.IDLE){
                int distance = Math.abs(e.getCurrentFloor()-floor);
                if(distance<minDistance){
                    minDistance = distance;
                    nearest = e;
                }
            }
        }
        return nearest;
    }

    //irrespective of direction and idle just the nearset find
    private Elevator findNearest(int floor) {
        Elevator nearest = elevators[0];
        int minDistance = Math.abs(elevators[0].getCurrentFloor() - floor);

        for (Elevator e : elevators) {
            int distance = Math.abs(e.getCurrentFloor() - floor);
            if (distance < minDistance) {
                minDistance = distance;
                nearest = e;
            }
        }

        return nearest;
    }

}
