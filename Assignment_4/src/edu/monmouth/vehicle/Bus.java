package edu.monmouth.vehicle;

public class Bus implements Vehicle, Comparable<Bus> {
	
	private int busLength;
    private PowerTypes powerSource;

    public Bus(PowerTypes powerSource, int busLength) throws BusException {
            setPowerSource(powerSource);
            setBusLength(busLength);
    }

    public int getBusLength() {
            return this.busLength;
    }

    public void setBusLength(int busLength) throws BusException {
    	
    	if (busLength < VehicleConstants.MIN_BUS_LENGTH || busLength > VehicleConstants.MAX_BUS_LENGTH) {
    		throw new BusException("Invalid bus length " + busLength + ": must be between " + VehicleConstants.MIN_BUS_LENGTH + " and " + VehicleConstants.MAX_BUS_LENGTH);
        }
    	
    	this.busLength = busLength;
    }

    public PowerTypes getPowerSource() {
            return this.powerSource;
    }

    public void setPowerSource(PowerTypes powerSource) {
            this.powerSource = powerSource;
    }

    @Override
    public void go() {
            System.out.println("Going...");
    }

    @Override
    public void stop() {
            System.out.println("Stopping...");
    }

    @Override
    public PowerTypes powerBy() {
            return getPowerSource();
    }
    
    @Override
	public boolean equals(Object otherObject) {
		
		if (otherObject == null) {
			return false;
		}
		
		if (!(otherObject instanceof Bus)) {
			if (this.getClass() != otherObject.getClass()) {
				return false;
			}
		}
		
		if (this == otherObject) {
			return true;
		}
		
		Bus otherCard = (Bus) otherObject;
		return this.busLength == otherCard.busLength && this.powerSource.equals(otherCard.powerSource);
		
	}
    
    @Override
	public int hashCode() {
		int result = powerSource.hashCode();
		result = 31 * result + busLength;
		return result;
	}

    @Override
	public int compareTo(Bus otherBus) {
		System.out.println("Bus compareTo() invoked: " + this + " compared to " + otherBus);

		int result = Integer.compare(this.busLength, otherBus.busLength);

		if (result == 0) {
			result = this.powerSource.compareTo(otherBus.powerSource);
		}

		return result;
	}

    @Override
    public String toString() {
            return "Bus - Bus Length: " + getBusLength() + " | Power Source " + getPowerSource();
    }

}
