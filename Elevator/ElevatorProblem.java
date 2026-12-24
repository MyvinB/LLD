package Elevator;


/*

An elevator system manages multiple elevators serving different floors in a building.
When someone requests an elevator, the system decides which one to dispatch.
Once inside, passengers select their destination floors.
The system needs to move elevators efficiently while handling multiple concurrent requests.


Requirements
1. There are 3 lifts in a 10 floor building.
2.a 9 digit input dial where we can enter numbers uptill 10 which would do respective actions.
3.There is an up and down button on each floor and that gets you in an ongoing lift once you press the button you get to the floor you want.
3. When a passenger presses a button we should assign that passenger a lift and a floor destination based on an avaialble lift at the time and the closes lift at the time.
4. No of passenger in the lift are curently infinite
5. A lift can carry multiple passengers at once.
6.If a number that is entered other than 0 to 10 inclusive and also the same floor the passeger is on we would throw and Error Invlaid foor entered

Out of scope
Weight of passenger
No of passengers
All lifts are operational not considering breakdowns


Entities:
ELevatorController: Buidling will hold Floors[10] and a Queue
Elevator: Lift will hold a Buttons of size 10 and passengers and the floor its currently on could be a currentFloor
Request:Consisting of an enum Up and Down and selectedFloor
ELevatorController


 */
public class ElevatorProblem {
}
