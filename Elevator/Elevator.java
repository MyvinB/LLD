package Elevator;

import java.util.HashSet;
import java.util.Set;

public class Elevator {
    int currentFloor;
    Set<Request> requests;


    Elevator(){
        requests = new HashSet<>();
        direction = Direction.IDLE;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    Direction direction;

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }


    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public boolean addRequest(Request request){
        if (request.getFloor() < 0 || request.getFloor() > 9) {
            return false;
        }
        if (request.getFloor() == currentFloor) {
            return true;
        }
        if (requests.contains(request)) {
            return false;
        }
        return requests.add(request);
    }

    public boolean hasRequestsAhead(Direction dir) {
        for (Request request : requests) {
            if (dir == Direction.UP && request.getFloor() > currentFloor) {
                return true;
            }
            if (dir == Direction.DOWN && request.getFloor() < currentFloor) {
                return true;
            }
        }
        return false;
    }

    public boolean hasRequestsAtOrBeyond(int floor, Direction dir) {
        for (Request request : requests) {
            if (dir == Direction.UP && request.getFloor() >= floor) {
                if (request.getRequestType() == RequestType.PICKUP_UP || request.getRequestType() == RequestType.DESTINATION) {
                    return true;
                }
            }
            if (dir == Direction.DOWN && request.getFloor() <= floor) {
                if (request.getRequestType() == RequestType.PICKUP_DOWN || request.getRequestType() == RequestType.DESTINATION) {
                    return true;
                }
            }
        }
        return false;
    }

    public void step() {
        if (requests.isEmpty()) {
            direction = Direction.IDLE;
            return;
        }

        if (direction == Direction.IDLE) {
            // Find nearest request to establish initial direction (deterministic)
            Request nearest = null;
            int minDistance = Integer.MAX_VALUE;

            for (Request req : requests) {
                int distance = Math.abs(req.getFloor() - currentFloor);
                if (distance < minDistance ||
                        (distance == minDistance && (nearest == null || req.getFloor() < nearest.getFloor()))) {
                    minDistance = distance;
                    nearest = req;
                }
            }

            direction = (nearest.getFloor() > currentFloor) ? Direction.UP : Direction.DOWN;
        }

        RequestType pickupType = (direction == Direction.UP) ? RequestType.PICKUP_UP : RequestType.PICKUP_DOWN;
        Request pickupRequest = new Request(currentFloor, pickupType);
        Request destinationRequest = new Request(currentFloor, RequestType.DESTINATION);

        if (requests.contains(pickupRequest) || requests.contains(destinationRequest)) {
            requests.remove(pickupRequest);
            requests.remove(destinationRequest);
            if (requests.isEmpty()) {
                direction = Direction.IDLE;
            }
            return;
        }

        if (!hasRequestsAhead(direction)) {
            direction = (direction == Direction.UP) ? Direction.DOWN : Direction.UP;
            return;
        }

        if (direction == Direction.UP) {
            currentFloor++;
        } else if (direction == Direction.DOWN) {
            currentFloor--;
        }
    }

}
