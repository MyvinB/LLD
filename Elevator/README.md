# Elevator (LLD)

Elevator control system low-level design implementation in Java. Three elevators serve a 10-floor building; the system picks one for each hallway call and moves them one floor at a time.

## Reference
- [Hello Interview — Elevator Problem Breakdown](https://www.hellointerview.com/learn/low-level-design/problem-breakdowns/elevator)

## Requirements
1. The building has 3 elevators and 10 floors, numbered 0 to 9.
2. In the hallway, a person presses up or down, and the system assigns one elevator to that call.
3. Inside an elevator, a passenger selects a destination floor.
4. An elevator can serve several requests in one trip and stop along the way.
5. Hallway calls from floors outside 0 to 9 are rejected.

Out of scope: capacity and weight limits, breakdowns, doors, displays, UI, concurrent access.

## Classes
- `ElevatorController` — owns the elevators, assigns hallway calls and advances time
- `Elevator` — current floor, direction and its own set of requests; decides its next move
- `Request` — a floor and a request type; two requests with the same values are equal
- `RequestType` — `PICKUP_UP`, `PICKUP_DOWN`, `DESTINATION`
- `Direction` — `UP`, `DOWN`, `IDLE`
- `ElevatorTest` — `main` runs checks for movement, elevator choice and invalid floors
- `ElevatorProblem` — problem statement and first-attempt notes

## API
| Method | Result |
|---|---|
| `ElevatorController.requestElevator(int floor, RequestType)` | Assigns the call to an elevator, or throws if the floor is invalid |
| `ElevatorController.step()` | Advances every elevator by one step |
| `Elevator.addRequest(Request)` | Adds a stop; returns `false` for an invalid floor or a duplicate |

## Choosing an elevator
1. The closest elevator already moving in the call's direction that has not passed the floor
2. Otherwise, the closest idle elevator
3. Otherwise, the closest elevator of any kind

## Moving an elevator
Each `step()` does one thing:
- With no requests, become idle.
- With a matching request for the current floor, stop and remove it.
- With nothing further ahead, turn around.
- Otherwise, move one floor.

An idle elevator first sets its direction towards its nearest request. A moving elevator skips hallway calls for the opposite direction and serves them on the way back.

## Design decisions
- **Each elevator holds its own requests**, because a call is assigned as soon as it is made, so the controller needs no queue.
- **Requests are a `Set`**, so pressing the same button twice adds one stop. Up and down calls on the same floor stay separate.
- **Direction is stored**, because the set of requests alone does not show which way the elevator is moving.
- **Time advances through `step()`**, so tests can check the state after every move without threads.

## Known gaps
- The controller has no method for selecting a floor inside an elevator; tests call `Elevator.addRequest` directly.
- A request for the elevator's current floor is treated as already served. If the elevator is moving away in the other direction, that call is lost.
- `requestElevator` does not return which elevator was assigned.
- Invalid floors throw a plain `RuntimeException` in the controller but return `false` in `Elevator`.

## Possible extensions
- Make dispatch rules swappable
- Add a lock per elevator for concurrent requests
- Support express elevators that serve only some floors

## Run
From the repository root:
```
javac -d out Elevator/*.java
java -cp out Elevator.ElevatorTest
```
