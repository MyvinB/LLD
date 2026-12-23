package AmazonLocker;

import java.util.List;

public class Driver {
    private Parcel parcel;
    private String name;

    Driver(String name, Parcel parcel){
        this.parcel = parcel;
        this.name = name;
    }

    public Parcel getParcel() {
        return parcel;
    }

    public void setParcel(Parcel parcel) {
        this.parcel = parcel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
