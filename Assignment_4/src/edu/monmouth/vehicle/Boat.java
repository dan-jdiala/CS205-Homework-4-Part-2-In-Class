package edu.monmouth.vehicle;

public class Boat implements Vehicle, Comparable<Boat> {

	private int boatLength;
    private PowerTypes powerSource;

    public Boat(PowerTypes powerSource, int boatLength) throws BoatException {
            setPowerSource(powerSource);
            setBoatLength(boatLength);
    }

    public int getBoatLength() {
            return this.boatLength;
    }

    public void setBoatLength(int boatLength) throws BoatException {
    	
    	if (boatLength < VehicleConstants.MIN_BOAT_LENGTH || boatLength > VehicleConstants.MAX_BOAT_LENGTH) {
    		throw new BoatException("Invalid boat length " + boatLength + ": must be between " + VehicleConstants.MIN_BOAT_LENGTH + " and " + VehicleConstants.MAX_BOAT_LENGTH);
        }
        
    	this.boatLength = boatLength;
    }

    public PowerTypes getPowerSource() {
            return this.powerSource;
    }

    public void setPowerSource(PowerTypes powerSource) {
            this.powerSource = powerSource;
    }

    @Override
    public void go() {
            System.out.println("Sailing...");
    }

    @Override
    public void stop() {
            System.out.println("Stopping...");
    }

    @Override
    public PowerTypes powerBy() {
            return this.powerSource;
    }
    
    @Override
	public boolean equals(Object otherObject) {
		
		if (otherObject == null) {
			return false;
		}
		
		if (!(otherObject instanceof Boat)) {
			if (this.getClass() != otherObject.getClass()) {
				return false;
			}
		}
		
		if (this == otherObject) {
			return true;
		}
		
		Boat otherCard = (Boat) otherObject;
		return this.boatLength == otherCard.boatLength && this.powerSource.equals(otherCard.powerSource);
		
	}
    
    @Override
	public int hashCode() {
		int result = powerSource.hashCode();
		result = 31 * result + boatLength;
		return result;
	}

    @Override
	public int compareTo(Boat otherBoat) {
		System.out.println("Boat compareTo() invoked: " + this + " compared to " + otherBoat);

		int result = Integer.compare(this.boatLength, otherBoat.boatLength);

		if (result == 0) {
			result = this.powerSource.compareTo(otherBoat.powerSource);
		}

		return result;
	}

    @Override
    public String toString() {
            return "Boat - Boat Length: " + getBoatLength() + " | Power Source: " + getPowerSource();
    }

}
