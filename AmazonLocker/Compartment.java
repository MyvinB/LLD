package AmazonLocker;

public class Compartment {
    private State state;
    private Size size;

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    Compartment(Size size){
        this.state = State.FREE;
        this.size = size;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    private Parcel parcel;

    public Parcel getParcel() {
        return parcel;
    }

    public void setParcel(Parcel parcel) {
        this.parcel = parcel;
        this.state = State.OCCUPIED;
    }

    public boolean isOccupied(){
        return state.equals(State.OCCUPIED);
    }

    public boolean isFree(){
        return state.equals(State.FREE);
    }


    public void markFree(){
        this.state = State.FREE;
        this.parcel = null;
    }

}
