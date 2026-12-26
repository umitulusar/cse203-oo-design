package edu.akdeniz.cse203.parking;

public final class ElectricScooter extends Vehicle{
    public ElectricScooter(LicensePlate plate){
        super(plate);
    }
    @Override
    public int spacesRequired(){
        return 1;
    }
}