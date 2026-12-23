package AmazonLocker;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Locker {
    private final Compartment[] compartments;
    private final HashMap<String,AccessToken> accessTokenMap;
    private final Random random;

    Locker(Compartment[] compartments){
        accessTokenMap =  new HashMap<>();
        this.random = new Random();
        this.compartments = compartments;
    }


    private Compartment getFreeCompartment(Size size){
        for(int i=0;i<compartments.length;i++){
            if(compartments[i].isFree() && compartments[i].getSize().equals(size)){
                return compartments[i];
            }
        }
        return null;
    }

    public Parcel getParcel(String tokenCode){
        AccessToken accessToken = accessTokenMap.get(tokenCode);
        if(accessToken==null){
            throw new RuntimeException("ERROR WRONG CODE ENTERED");
        }
        if(accessToken.isExpired()){
            throw new RuntimeException("Access token has expired");
        }
        Compartment compartment = accessToken.getCompartment();
        Parcel parcel = compartment.getParcel();
        clearDeposit(accessToken);
        return parcel;
    }


    public String addPackage(Parcel parcel){
        //edge cases
        Size size = parcel.getSize();
        Compartment compartment  = getFreeCompartment(size);
        if(compartment==null){
            throw new RuntimeException("Compartment SIZE "+size+"Not available");
        }
        AccessToken accessToken = generateAccessToken(compartment);
        accessTokenMap.put(accessToken.getCode(),accessToken);
        compartment.setParcel(parcel);
        return accessToken.getCode();
    }


    private AccessToken generateAccessToken(Compartment compartment) {
        String code = String.format("%06d", random.nextInt(1_000_000));
        Instant expiration = Instant.now().plus(7, ChronoUnit.DAYS);
        return new AccessToken(code, expiration, compartment);
    }


    public List<Parcel> getExpiredParcel(){
        List<Parcel> listParcel = new ArrayList<>();
        for (AccessToken accessToken : new ArrayList<>(accessTokenMap.values())){
            if (accessToken.isExpired()) {
                Compartment compartment = accessToken.getCompartment();
                listParcel.add(compartment.getParcel());
                clearDeposit(accessToken);
            }
        }
        return listParcel;
    }

    private void clearDeposit(AccessToken accessToken) {
        Compartment compartment = accessToken.getCompartment();
        compartment.markFree();
        accessTokenMap.remove(accessToken.getCode());
    }

}
